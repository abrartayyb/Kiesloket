package com.example.electionsbackend.profanityFilter;

import com.example.electionsbackend.profanityFilter.bodyCaching.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;

import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ProfanityInterceptor implements HandlerInterceptor {
    private Set<String> inappropriateWords;
    private ObjectMapper objectMapper;


    public ProfanityInterceptor(Set<String> inappropriateWords, ObjectMapper objectMapper) {
        this.inappropriateWords = inappropriateWords;
        this.objectMapper = objectMapper;
    }

    /**
     * Initialize the interceptor after Spring creates the bean.
     */
    @PostConstruct
    public void init() {
        this.objectMapper = new ObjectMapper();
        this.inappropriateWords = loadInappropriateWords();
    }

    /**
     * Loads inappropriate words from the inappropriateLanguage.json configuration file.
     */
    private Set<String> loadInappropriateWords() {
        Set<String> words = new HashSet<>();
        try {
            ClassPathResource resource = new ClassPathResource("JsonFiles/profanity.json");

            InputStream inputStream = resource.getInputStream();

            JsonNode rootNode = objectMapper.readTree(inputStream);

            JsonNode wordsNode = rootNode.get("inappropriateWords");

            if (wordsNode != null && wordsNode.isArray()) {
                for (JsonNode wordNode : wordsNode) {
                    String word = wordNode.asText().toLowerCase();
                    words.add(word);
                }
            }
        } catch (IOException e) {
            // Log error but continue with empty set to avoid breaking the application
            System.err.println("Error loading inappropriate words: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error loading inappropriate words: " + e.getMessage());
            e.printStackTrace();
        }
        return words;
    }

    /**
     * Intercepts incoming requests and checks for inappropriate language in request body.
     * Excludes password fields from content filtering as per requirements.
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Only check POST, PUT, and PATCH requests that might contain user content
        String method = request.getMethod();
        if (!"POST".equals(method) && !"PUT".equals(method) && !"PATCH".equals(method)) {
            return true;
        }

        // Get request body for content filtering
        String requestBody = getRequestBody(request);
        if (requestBody == null || requestBody.trim().isEmpty()) {
            return true;
        }

        // Parse JSON and check for inappropriate content
        try {
            JsonNode jsonNode = objectMapper.readTree(requestBody);
            boolean hasInappropriateContent = containsInappropriateLanguage(jsonNode);
            if (hasInappropriateContent) {
                sendInappropriateLanguageResponse(response);
                return false;
            }
        } catch (Exception e) {
            // If JSON parsing fails, continue with request checking the raw content for inappropriate language
            boolean hasInappropriateContent = containsInappropriateLanguageInText(requestBody);
            if (hasInappropriateContent) {
                sendInappropriateLanguageResponse(response);
                return false;
            }
        }
        return true;
    }

    /**
     * Reads and returns the request body as a string.
     * Uses a cached request wrapper to allow multiple reads of the request body.
     */
    private String getRequestBody(HttpServletRequest request) {
        if (request == null) {
            return null;
        }

        if (request instanceof CachedBodyHttpServletRequest cachedRequest) {
            return cachedRequest.getBody();
        }

        try {
            InputStream inputStream = request.getInputStream();
            if (inputStream == null) {
                return null;
            }
            try (Scanner scanner = new Scanner(inputStream)) {
                StringBuilder stringBuilder = new StringBuilder();
                while (scanner.hasNextLine()) {
                    stringBuilder.append(scanner.nextLine());
                }
                return stringBuilder.toString();
            }
        } catch (IOException e) {
            return null;
        }
    }

    /**
     * Checks JSON node for inappropriate language.
     * Excludes password fields from checking
     */
    private boolean containsInappropriateLanguage(JsonNode node) {
        return checkNodeRecursively(node, "");
    }

    /**
     * Checks JSON structure to check for inappropriate content.
     * Skips password-related fields
     */
    private boolean checkNodeRecursively(JsonNode node, String fieldPath) {
        if (node.isTextual()) {
            // Skip password fields
            if (isPasswordField(fieldPath)) {
                return false;
            }
            return containsInappropriateLanguageInText(node.asText());
        } else if (node.isObject()) {
            Iterator<String> fieldNames = node.fieldNames();
            while (fieldNames.hasNext()) {
                String fieldName = fieldNames.next();
                String newPath = fieldPath.isEmpty() ? fieldName : fieldPath + "." + fieldName;
                if (checkNodeRecursively(node.get(fieldName), newPath)) {
                    return true;
                }
            }
        } else if (node.isArray()) {
            for (int i = 0; i < node.size(); i++) {
                if (checkNodeRecursively(node.get(i), fieldPath + "[" + i + "]")) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Determines if a field path represents a password field that should be excluded from filtering.
     */
    private boolean isPasswordField(String fieldPath) {
        String lowerFieldPath = fieldPath.toLowerCase();
        return lowerFieldPath.contains("password") ||
                lowerFieldPath.contains("passwd") ||
                lowerFieldPath.contains("pwd");
    }

    /**
     * Checks if text contains inappropriate language.
     * Uses word boundary matching to ensure only complete words are flagged.
     */
    private boolean containsInappropriateLanguageInText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return false;
        }

        String lowerText = text.toLowerCase();

        for (String word : inappropriateWords) {
            // Use word boundaries to match complete words only -- prevent false positives
            String pattern = "\\b" + Pattern.quote(word) + "\\b";
            if (Pattern.compile(pattern, Pattern.CASE_INSENSITIVE).matcher(lowerText).find()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Sends HTTP 400 response when inappropriate language is detected.
     * Asks user to update their language used within the request
     */
    private void sendInappropriateLanguageResponse(HttpServletResponse response) throws IOException {
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String jsonResponse = "{"
                + "\"error\": \"Inappropriate Language Detected\","
                + "\"message\": \"Please change the language you have used. Inappropriate language is not allowed.\","
                + "\"statusCode\": 400"
                + "}";

        response.getWriter().write(jsonResponse);
    }
}
