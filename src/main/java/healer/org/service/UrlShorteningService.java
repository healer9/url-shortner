package healer.org.service;

import healer.org.generator.AtomicCounterHashGenerator;
import healer.org.generator.HashGenerator;
import healer.org.request.CreateShortUrlRequest;
import healer.org.response.CreateShortUrlResponse;

public class UrlShorteningService {

    private static final String PREFIX = System.getenv().getOrDefault(
            "SHORT_URL_PREFIX",
            "https://localhost:8080"
    );
    private static final HashGenerator HASH_GENERATOR = new AtomicCounterHashGenerator();

    private static String constructFinalUrl(String shortUrl) {
        return PREFIX + "/" +shortUrl;
    }

    public static String getShortenUrl(String longUrl) {
        try {
            CreateShortUrlRequest request = new CreateShortUrlRequest(longUrl);
            String shortCode = HASH_GENERATOR.generate(request.getLongUrl());
            String shortUrl = constructFinalUrl(shortCode);
            CreateShortUrlResponse response = new CreateShortUrlResponse(shortUrl);
            return response.getShortUrl();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
