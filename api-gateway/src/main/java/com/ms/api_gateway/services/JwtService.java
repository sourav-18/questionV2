package com.ms.api_gateway.services;

import com.ms.api_gateway.dto.JwtTokenDataDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private  String secretKey;

    @Value("${jwt.expirationMs}")
    private int jwtExpirationMs;

    private SecretKey generateKey(){
        byte [] decode= Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(decode);
    }

    public String generateToken(String subject, JwtTokenDataDto jwtTokenDataDto){
        Map<String, Object> claims=new HashMap<>();
        claims.put("data",jwtTokenDataDto);
        return Jwts
                .builder()
                .claims()
                .add(claims)
                .subject(subject)
                .issuer("DCB")
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+jwtExpirationMs))
                .and()
                .signWith(generateKey())
                .compact();
    }


    public Claims extractAllclaims(String token){
        try{
            return Jwts.parser()
                    .verifyWith(generateKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            return null;
        }

    }

}
