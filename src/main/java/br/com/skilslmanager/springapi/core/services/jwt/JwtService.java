package br.com.skilslmanager.springapi.core.services.jwt;

public interface JwtService {
    String generatedAccessToken(String sub);
    String getSubFromAccessToken(String accessToken);

    String generateRefreshToken(String sub);
    String getSubFromRefreshToken(String refreshToken);

}
