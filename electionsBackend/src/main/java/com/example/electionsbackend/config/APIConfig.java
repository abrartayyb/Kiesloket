package com.example.electionsbackend.config;

import com.example.electionsbackend.profanityFilter.ProfanityInterceptor;
import com.example.electionsbackend.profanityFilter.bodyCaching.CachedBodyFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.electionsbackend.authentication.JWTResponseInterceptor;

@Configuration
public class APIConfig implements WebMvcConfigurer {
    @Value("${app.frontend.url}")
    private String frontendURL;

    private JWTResponseInterceptor jwtResponseInterceptor;
    private final ProfanityInterceptor profanityInterceptor;

    public APIConfig(JWTResponseInterceptor jwtResponseInterceptor, ProfanityInterceptor profanityInterceptor) {
        this.jwtResponseInterceptor = jwtResponseInterceptor;
        this.profanityInterceptor = profanityInterceptor;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(frontendURL)
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders(
                        HttpHeaders.AUTHORIZATION,
                        HttpHeaders.CONTENT_TYPE
                )
                .exposedHeaders(
                        HttpHeaders.AUTHORIZATION,
                        HttpHeaders.CONTENT_TYPE
                )
                .allowCredentials(true)
                .maxAge(3600); // Cache preflight requests for 1 hour
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Refreshes JWToken in case of successful request
        registry.addInterceptor(jwtResponseInterceptor);
        // Filter for unwanted language
        registry.addInterceptor(profanityInterceptor);
    }

    /**
     * Registers the cached body filter to wrap requests containing it
     * This filter must run before the inappropriate language interceptor.
     *
     * @return FilterRegistrationBean for the cached body filter
     */
    @Bean
    public FilterRegistrationBean<CachedBodyFilter> cachedBodyFilter() {
        FilterRegistrationBean<CachedBodyFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new CachedBodyFilter());
        registrationBean.addUrlPatterns("/api/*", "/authentication/*");
        registrationBean.setOrder(1); // Ensure it runs early in the filter chain
        return registrationBean;
    }
}
