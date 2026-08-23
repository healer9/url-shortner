package healer.org;

import healer.org.service.UrlShorteningService;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        final int urlLength = args.length;
        System.out.println("Number of URLs: " + urlLength);

        Map<String, String> map = new HashMap<>();
        for (String arg : args) {
            String shortUrl = UrlShorteningService.getShortenUrl(arg);
            map.put(shortUrl, arg);
        }

        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }

}