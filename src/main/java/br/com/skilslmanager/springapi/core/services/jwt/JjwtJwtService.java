package br.com.skilslmanager.springapi.core.services.jwt;

import br.com.skilslmanager.springapi.config.JwtConfigProperties;
import br.com.skilslmanager.springapi.core.exceptions.JwtServiceException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JjwtJwtService implements JwtService{
private final JwtConfigProperties jwtConfigProperties;

    //retorna o token
    @Override
    public String generatedAccessToken(String sub) {
       return generateToken(sub, jwtConfigProperties.getAccessSecret(), jwtConfigProperties.getAccessExpiresIn());
    }
    //pega o subject de um token
    @Override
    public String getSubFromAccessToken(String accessToken) {
     return getSubFromToken(accessToken, jwtConfigProperties.getAccessSecret());
    }

    @Override
    public String generateRefreshToken(String sub) {
        return generateToken(sub, jwtConfigProperties.getRefreshSecret(), jwtConfigProperties.getRefreshExpiresIn());
    }

    @Override
    public String getSubFromRefreshToken(String refreshToken) {
        return getSubFromToken(refreshToken, jwtConfigProperties.getRefreshSecret());
    }


    private String generateToken(String sub, String secret, Long expiresIn) {
        var now = Instant.now();
        var expiration = now.plusSeconds(expiresIn);
        var key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder().subject(sub).issuedAt(Date.from(now))
                .expiration(Date.from(expiration))
                .signWith(key)
                //compacta tudo e retorna o token jwt
                .compact();

    }

    private String getSubFromToken(String token, String secret) {
        var key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        try {
            return Jwts.parser().verifyWith(key).build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        }catch (JwtException e){
            throw new JwtServiceException(e.getLocalizedMessage());
        }
    }
}
