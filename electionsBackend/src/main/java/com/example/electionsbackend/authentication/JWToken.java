package com.example.electionsbackend.authentication;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import javax.crypto.spec.SecretKeySpec;

import com.example.electionsbackend.model.UserType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;

// JWT Token implementation using username as the unique identifier, both subject and primary identifier since it's unique in the system
public class JWToken {
    /**
     * Requirements from the PowerPoint
     * sub = callName (username) - serves as both subject and unique identifier
     * iss = issuer (backend application)
     * jwtoken = attribute name for storing token in request
     * expiration = current time + session length from application properties
     */
    private static final String JWT_CALLNAME_CLAIM = "sub";
    private static final String JWT_ISSUER_CLAIM = "iss";
    public static final String JWT_ATTRIBUTE_NAME = "jwtoken";
    private static final String JWT_ATTRIBUTE_ROLE = "role";

    private final String callName;
private final UserType role;

    public JWToken(String callName, UserType role) {
        this.callName = callName;
        this.role = role;
    }

    public String getCallName() {
        return callName;
    }


    public UserType getRole() {
        return role;
    }

    public String encode(String issuer, String passphrase, int expiration) {
        Key key = getKey(passphrase);
        return Jwts.builder()
                .claim(JWT_CALLNAME_CLAIM, this.callName)
                .claim(JWT_ATTRIBUTE_ROLE, this.role)
                .setIssuer(issuer)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration * 1000L))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    private static Key getKey(String passphrase) {
        byte[] hmacKey = passphrase.getBytes(StandardCharsets.UTF_8);
        return new SecretKeySpec(hmacKey, SignatureAlgorithm.HS512.getJcaName());
    }

    public static JWToken decode(String token, String issuer, String passphrase)
            throws ExpiredJwtException, MalformedJwtException {
        // Validate the token string, extract the claims
        Key key = getKey(passphrase);
        Jws<Claims> jws = Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token);
        Claims claims = jws.getBody();
        // check issuer claim
        if (!claims.get(JWT_ISSUER_CLAIM).toString().equals(issuer)) {
            throw new MalformedJwtException("Invalid issuer");
        }
        // build token from the extracted claims - only using username
        JWToken jwToken = new JWToken(
                claims.get(JWT_CALLNAME_CLAIM).toString(),
                claims.get("role", UserType.class)
        );
        return jwToken;
    }
}