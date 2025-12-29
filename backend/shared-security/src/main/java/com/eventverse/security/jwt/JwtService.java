package com.eventverse.security.jwt;

import com.eventverse.security.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import javax.crypto.SecretKey;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JwtService {

    public static final String CLAIM_ROLES = "roles";
    public static final String CLAIM_USER_ID = "userId";

    private final JwtProperties properties;
    private final SecretKey signingKey;

    public JwtService(JwtProperties properties) {
        this.properties = properties;
        this.signingKey = Keys.hmacShaKeyFor(properties.getSecret().getBytes());
    }

    public String generateToken(String username,
                                String userId,
                                Collection<String> roles,
                                Map<String, Object> additionalClaims) {
        Claims claims = Jwts.claims();
        claims.setSubject(username);
        claims.put(CLAIM_USER_ID, userId);
        claims.put(CLAIM_ROLES, roles);
        if (additionalClaims != null) {
            claims.putAll(additionalClaims);
        }

        Date now = new Date();
        Date expiry = new Date(now.getTime() + properties.getExpirationMs());

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (Exception ex) {
            return false;
        }
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(signingKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUserId(String token) {
        return extractAllClaims(token).get(CLAIM_USER_ID, String.class);
    }

    public String extractUserIdFromHeader(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new IllegalStateException("Authorization header manquant ou invalide");
        }
        String token = authorizationHeader.substring(7);
        return extractUserId(token);
    }

    @SuppressWarnings("unchecked")
    public Authentication buildAuthentication(String token) {
        Claims claims = extractAllClaims(token);
        List<String> roles = (List<String>) claims.getOrDefault(CLAIM_ROLES, List.of());
        List<SimpleGrantedAuthority> authorities = roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
        return new UsernamePasswordAuthenticationToken(
                claims.getSubject(),
                null,
                authorities
        );
    }
}

