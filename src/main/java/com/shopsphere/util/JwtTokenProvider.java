package com.shopsphere.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${jwt.secret:ShopSphere_Secret_Key_2024_Very_Secure_Key_For_JWT_Token_Generation}")
    private String jwtSecret;

    @Value("${jwt.expiration:86400000}")
    private long jwtExpirationMs;

    // SecretKey baar-baar generate karne ke bajaye ek helper method bana diya
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String userId, String email, String role) {
        return Jwts.builder()
                .subject(userId)                  // FIXED: setSubject() ab subject() ban gaya hai
                .claim("email", email)
                .claim("role", role)
                .issuedAt(new Date())             // FIXED: setIssuedAt() ab issuedAt() hai
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs)) // FIXED: setExpiration() ab expiration() hai
                .signWith(getSigningKey())        // FIXED: Algorithm pass karne ki zaroorat nahi, key size se automatic select hota hai
                .compact();
    }

    public String getUserIdFromToken(String token) {
        return Jwts.parser()                     // FIXED: parserBuilder() ab sirf parser() hai
                .verifyWith(getSigningKey())     // FIXED: setSigningKey() ab verifyWith() hai
                .build()
                .parseSignedClaims(token)        // FIXED: parseClaimsJws() ab parseSignedClaims() hai
                .getPayload()                    // FIXED: getBody() ab getPayload() ban gaya hai
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getEmailFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("email", String.class);      // FIXED: Direct type-safe casting
    }

    public String getRoleFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("role", String.class);       // FIXED: Direct type-safe casting
    }
}