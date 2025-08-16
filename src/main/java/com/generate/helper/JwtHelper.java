package com.generate.helper;


import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtHelper {

    private final String secString = "u8hQmzYE9fR1sV3Zb7cKvJXPcLsTgDdNrBhEjwWxvYaZoLgPfMuNxKrTfVpSzQ2a";
    private final SecretKey key = Keys.hmacShaKeyFor(secString.getBytes(StandardCharsets.UTF_8));

    public String geneRateToken(String username) {
        HashMap<String, Object> claims = new HashMap<>();
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 120)) // 2 hours
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    public String extractUserName(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    public Date extractExpirationTime(String token) {
        return extractClaims(token, Claims::getExpiration);
    }

    public <T> T extractClaims(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpiration(String token) {
        return extractExpirationTime(token).before(new Date());
    }

    public boolean isTokenValid(String token, String userName) {
        final String extractedUserName = extractUserName(token);
        return (extractedUserName.equals(userName) && !isTokenExpiration(token));
    }
}
