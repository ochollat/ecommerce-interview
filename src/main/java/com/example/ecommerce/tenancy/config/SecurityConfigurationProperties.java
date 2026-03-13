package com.example.ecommerce.tenancy.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Setter
@Getter
@Configuration
@ConfigurationProperties(prefix = "app.security")
public class SecurityConfigurationProperties {
    private String jwtSecret;
    private Long jwtExpiration;
    private Long jwtRefreshExpiration;
}
