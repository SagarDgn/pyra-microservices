package pyra.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtils {
    private JwtUtils(){}

    private static final MacAlgorithm ALGORITHM= Jwts.SIG.HS256;
    private static final SecretKey SECRET_KEY= ALGORITHM.key().build();
    private static final long EXPIRATION_TIME= 1000*60*60;

    public static String generateToken(String subject, String role){
        return Jwts.builder()
                .subject(subject)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    public static String extractSubjectFromToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        } catch (JwtException e) {
            throw  new RuntimeException("Invalid token" +e.getMessage());
        }
    }

    public static String extractRoleFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return claims.get("role", String.class);

        } catch (JwtException e) {
            throw  new RuntimeException("Invalid token" +e.getMessage());
        }
    }

    public static boolean isTokenExpired(String token){
        try{

            Date expiration= Jwts.parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getExpiration();
            return expiration.before(new Date());

        }catch (JwtException e){
            return true;
        }
    }

    public static boolean isTokenValid(String token, String subject){
        try{
            String extractedSubject= extractSubjectFromToken(token);
            return extractedSubject.equals(subject) && isTokenExpired(token);
        }catch (JwtException e){
            return false;
        }
    }
}
