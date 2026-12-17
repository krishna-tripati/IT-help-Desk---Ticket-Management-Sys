package IT_HelpDesk.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;
    public String generateToken(UserDetails userDetails) {

        SecretKey key = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secretKey));

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("role", userDetails.getAuthorities().iterator().next().getAuthority())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() +1000 * 60 * 60))
                .signWith(key)
                .compact();

    }


    //extract username from JWT
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }


    private Claims extractAllClaims(String token) {
        SecretKey key = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secretKey));

        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }


    //Validate JWT
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername());
    }

}
