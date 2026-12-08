package com.gamelog.api.game;

import java.time.Instant;
import java.time.LocalDate;

import com.gamelog.api.game.provider.ProviderGame;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Copia local de un juego del provveedor externo
@Entity
@Table (name = "games")

public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String provider;

    @Column(name = "external_id", nullable = false)
    private Long externalId;

    @Column(nullable = false)
    private String name;
    private String slug;
    private String summary;

    @Column(name = "cover_url", length = 500)
    private String coverUrl;

    @Column(name = "released_on")
    private LocalDate releasedOn;
    private String genres;
    private String platforms;

    @Column(name = "cached_at", nullable = false)
    private Instant cachedAt = Instant.now();

    @Column(name = "detail_cached_at")
    private Instant detailCachedAt;

    public void applyBasics(ProviderGame source) {
        this.name = truncate(source.name(), 255);
        this.slug = truncate(source.slug(), 255);
        this.coverUrl = truncate(source.coverUrl(), 500);
        this.releasedOn = source.releasedOn();
        this.genres = source.genres();
        this.platforms = source.platforms();
        this.cachedAt = Instant.now();
        if (source.detailed()) {
            this.summary = source.summary();
            this.detailCachedAt = Instant.now();
        }
    }
    private static String truncate(String value, int max) {
        if (value == null) {
            return null;
        }
        return value.length() <= max ? value : value.substring(0, max);
    }
    public Long getId() {
        return id;
    }
    public String getProvider() {
        return provider;
    }
    public void setProvider(String provider) {
        this.provider = provider;
    }
    public Long getExternalId() {
        return externalId;
    }
    public void setExternalId(Long externalId) {
        this.externalId = externalId;
    }
    public String getName() {
        return name;
    }
    public String getSlug() {
        return slug;
    }
    public String getSummary() {
        return summary;
    }
    public String getCoverUrl() {
        return coverUrl;
    }
    public LocalDate getReleasedOn() {
        return releasedOn;
    }
    public String getGenres() {
        return genres;
    }
    public String getPlatforms() {
        return platforms;
    }
    public Instant getCachedAt() {
        return cachedAt;
    }
    public Instant getDetailCachedAt() {
        return detailCachedAt;
    }
}
