package com.example.localKnowledgeExchange.service;

import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.*;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET_KEY="mysupersecretkeymysupersecretkey";
    private static final long Expiration=1000*60*60; //1 hour

    private Key getSignKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(String email){
        return Jwts.builder().setSubject(email).setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+Expiration))
                .signWith(getSignKey(), SignatureAlgorithm.HS256).compact();
    }

    public String extractEmail(String token){
        return Jwts.parserBuilder().setSigningKey(getSignKey())
                .build().parseClaimsJws(token).getBody()
                .getSubject();
    }
    public boolean isTokenValid(String token,String userEmail){
        return (userEmail.equals(extractEmail(token)) && !isTokenExpired(token));
    }
    public boolean isTokenExpired(String token){
        return Jwts.parserBuilder().setSigningKey(getSignKey()).build()
                .parseClaimsJws(token).getBody().getExpiration().before(new Date());
    }

}
