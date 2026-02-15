package com.example.ehr.security.utils;

import com.example.ehr.security.CustomUserDetailService;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final RsaKeyProvider keyProvider;

    private static final long EXPIRATION = 1000 * 60 * 15; // 15 min

    public String generateToken(UserDetails user) {

        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("roles", user.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(keyProvider.getPrivateKey(), SignatureAlgorithm.RS256)
                .compact();
    }


    public Claims validateToken(String token) {

        return Jwts.parser()
                .verifyWith(keyProvider.getPublicKey()) // use verifyWith() for public key
                .build()
                .parseSignedClaims(token)
                .getPayload();               // returns
    }
}

