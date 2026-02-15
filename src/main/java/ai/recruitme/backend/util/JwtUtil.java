package ai.recruitme.backend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Component
public class JwtUtil {
    // In production, move this secret to an environment variable
    @Value("${recruitme.jwt.secret}")
    private String secret;

    @Value("${recruitme.jwt.expiration}")
    private long expiration;

    private Key key;

    @PostConstruct
    public void init() {
        // This ensures the key is ready as soon as the app starts
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }
    public String generateToken(UUID userId, UUID orgId, String role) {
        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("orgId", orgId.toString())
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }
}