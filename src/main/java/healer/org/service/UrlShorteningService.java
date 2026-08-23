package healer.org.service;

import healer.org.request.CreateShortUrlRequest;

public class UrlShorteningService {

    public static String getShortenUrl(String longUrl) {
        try {
            CreateShortUrlRequest request = new CreateShortUrlRequest(longUrl);

            return "";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
