package com.example.TaskManagementTool.Security;

//import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.example.TaskManagementTool.Entity.UserAuth;
import com.example.TaskManagementTool.Enum.Permission;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

    private final SecretKey key;
    private final long EXPIRATION_TIME = 1000L * 60 * 60 * 12; // 12 hours

    public JWTUtil() {
        String secret = System.getenv("JWT_SECRET");

        // ⚠️ MUST be at least 32 characters
        if (secret == null || secret.length() < 32) {
            secret = "my-super-secret-key-that-is-at-least-32-characters!";
        }

        this.key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(UserAuth user) {

        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole().name());

        Set<Permission> perms = RolePermissionConfig
                .getRoleBasePermission()
                .get(user.getRole());

        if (perms != null) {
            claims.put("permissions",
                    perms.stream().map(Enum::name).collect(Collectors.toList()));
        }

        Date now = new Date();
        Date expiry = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .claims(claims)
                .subject(user.getUserOfficialEmail())
                .issuedAt(now)
                .expiration(expiry)
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public Claims getClaims(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }

    public String getUserEmail(String token) {
        return getClaims(token).getSubject();
    }
    public String extractToken(String header) {
      if(header != null && header.startsWith("Bearer ")) {
    	  return header.substring(7);
      }
      return null;
    }
}



























