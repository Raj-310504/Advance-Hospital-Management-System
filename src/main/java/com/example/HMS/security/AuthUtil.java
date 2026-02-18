package com.example.HMS.security;

import com.example.HMS.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;


@Component // create bean
public class AuthUtil {

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(User user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId", user.getId().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000*60*10))// expire in 10 mins(1000 ms,60 sec,10 min)
                .signWith(getSecretKey())
                .compact();// final generate jwt string
    }

    // username extract method
    public String getUsernameFromToken(String token) {
        Claims claims =  Jwts.parser()
                .verifyWith(getSecretKey())// verify signature
                .build()
                .parseSignedClaims(token) // token decode
                .getPayload();
        return claims.getSubject();// return username
    }
}


// jwt flow :
// user login -> AuthenticationManager verify -> AuthUtil generate token ->
// frontend receives token -> frontend sends token in header -> jwt filter validate -> username extract -> access granted