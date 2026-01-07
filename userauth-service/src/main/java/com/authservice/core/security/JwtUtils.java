package com.authservice.core.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Claims;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtils {
    private JwtUtils(){}

    private static final MacAlgorithm ALGORITHM= Jwts.SIG.HS256;
    private static final SecretKey SECRET_KEY= ALGORITHM.key().build();
    private static final Long EXPIRATION_TIME= (long) (1000 *60 *60);


    public static String generateToken(String userName, String role){
        return Jwts.builder()
                .subject(userName)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    public static String extractUserNameFromToken(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public static Boolean isTokenExpired(String token){
        try {
             Date expiration= Jwts.parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getExpiration();

             return expiration.before(new Date());
        }catch (JwtException e){
            return  true;
        }
    }

    public static Boolean validateToken(String token, String userName){
        try{
            String extractedUserName= extractUserNameFromToken(token);
            return extractedUserName.equals(userName) && !isTokenExpired(token);

        }catch (JwtException e){
            return false;
        }
    }

    public static String extractRoleFromToken(String token){
        Claims claims= Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.get("role", String.class);
    }


}
