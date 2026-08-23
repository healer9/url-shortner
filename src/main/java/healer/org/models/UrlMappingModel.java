package healer.org.models;

import java.time.Instant;
import java.util.Objects;

public class UrlMappingModel {

    private final Long id;
    private final String longUrl;
    private final String shortCode;
    private final Instant createdAt;
    private final Instant expiresAt;

    public UrlMappingModel(Long id, String longUrl, String shortCode, Instant expiresAt) {
        this.id = id;
        this.longUrl = requireNonBlank(longUrl, "longUrl");
        this.shortCode = requireNonBlank(shortCode, "shortCode");
        this.createdAt = Instant.now();
        this.expiresAt = expiresAt;
    }

    public Long getId() {
        return id;
    }

    public String getLongUrl() {
        return longUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public boolean isExpired() {
        return expiresAt != null && !expiresAt.isAfter(Instant.now());
    }

    private static String requireNonBlank(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " must not be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }

        return value;
    }
}
