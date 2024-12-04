package br.com.skilslmanager.springapi.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix ="br.com.skilslmanager.springapi.jwt")
public class JwtConfigProperties {
    private String accessSecret;
    private Long accessExpiresIn;

    private String refreshSecret;
    private Long refreshExpiresIn;
}
