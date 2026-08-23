package healer.org.request;

import java.util.Objects;

public class CreateShortUrlRequest {

    private final String longUrl;

    public CreateShortUrlRequest(String longUrl) {
        this.longUrl = requireNonBlank(longUrl);
    }

    public String getLongUrl() {
        return longUrl;
    }

    private static String requireNonBlank(String value) {
        Objects.requireNonNull(value, "longUrl must not be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException("longUrl must not be blank");
        }

        return value;
    }
}
