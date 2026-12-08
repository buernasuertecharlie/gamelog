package com.gamelog.api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Propiedades propias de la aplicación (prefijo {@code app} en application.yml). */

@ConfigurationProperties(prefix = "app")


public record AppProperties(Jwt jwt, Games games) {

    public record Jwt(String secret, long expirationMinutes) {
    }
    public record Games(String provider, int detailTtlDays, Rawg rawg, Igdb igdb) {
    }
    public record Rawg(String baseUrl, String apiKey) {
    }
    public record Igdb(String clientId, String clientSecret) {
    }
}
