package com.example.ch36;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.Date;
@Service
public class TokenService {
    private final Algorithm algorithm;
    public TokenService(AuthProperties props) {
        this.algorithm = Algorithm.HMAC256(props.jwtSecret());
    }
    public String issue(String username) {
        return JWT.create()
            .withSubject(username)
            .withIssuedAt(Date.from(Instant.now()))
            .withExpiresAt(Date.from(Instant.now().plusSeconds(3600)))
            .sign(algorithm);
    }
    public String verify(String token) {
        try {
            return JWT.require(algorithm).build().verify(token).getSubject();
        } catch (JWTVerificationException e) {
            throw new RuntimeException("Invalid token");
        }
    }
}
