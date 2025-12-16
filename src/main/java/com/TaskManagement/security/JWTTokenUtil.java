package com.TaskManagement.security;

import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.TaskManagement.Enum.Role;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JWTTokenUtil {

    private final String jwtSecret = "JWTTOKEN";
    private final long expireJWT = 8400000;   

    public String generateToken(String userOfficialEmail) {

//        List<String> authorities = roles.stream()
//                .map(role -> "ROLE_" + role.name())
//                .collect(Collectors.toList());

        return Jwts.builder()
                .setSubject(userOfficialEmail)
//                .claim("roles", authorities)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expireJWT))
                .signWith(SignatureAlgorithm.HS512, jwtSecret) // correct algorithm for string secret
                .compact();
    }

    public String extractUserName(String token) {
        return getClaims(token).getSubject();
    }

    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(jwtSecret)
                .parseClaimsJws(token)
                .getBody();
    }
}

