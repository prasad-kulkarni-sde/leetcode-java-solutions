package Strings;

/*Note: This is a companion problem to the System Design problem: Design TinyURL.
TinyURL is a URL shortening service where you enter a URL such as https://leetcode.com/problems/design-tinyurl and it returns a short
 URL such as http://tinyurl.com/4e9iAk. Design a class to encode a URL and decode a tiny URL.

There is no restriction on how your encode/decode algorithm should work. You just need to ensure that a URL can be encoded to a tiny URL
 and the tiny URL can be decoded to the original URL.

Implement the Solution class:

Solution() Initializes the object of the system.
String encode(String longUrl) Returns a tiny URL for the given longUrl.
String decode(String shortUrl) Returns the original long URL for the given shortUrl. It is guaranteed that the given shortUrl was encoded by
 the same object.

 Bad question, nothing in this, hence was able to solve this */
 class Codec {

    public String encode(String longUrl) {
        return longUrl;

    }

    public String decode(String shortUrl) {
        return shortUrl;
    }
}
public class Strings_Med_535_Encode_and_Decode_TinyURL {
    public static void main(String[] args) {

    }
}
/* Another solution

public class Codec {

    private final String PREFIX = "http://tinyurl.com/";
    private Map<String, String> shortToLong = new HashMap<>();
    private Map<String, String> longToShort = new HashMap<>();

    public String encode(String url) {
        String hash = hash(url);
        shortToLong.put(hash, url);
        longToShort.put(url, hash);
        return PREFIX + hash;
    }

    public String decode(String tinyUrl) {
        if (tinyUrl == null || tinyUrl.isEmpty())
            throw new IllegalArgumentException("Null or empty URL passed");

        String hash = tinyUrl.split(PREFIX)[1];

        if (hash == null || hash.isEmpty())
            throw new IllegalArgumentException("Invalid short url");

        String url = shortToLong.get(hash);

        if (url == null)
            return "";

        return url;
    }

    private String hash(String url) {
        String chars = "1234567890abcdefghijklmnopqrstvuwxyz";
        StringBuilder sb = new StringBuilder();
        do {
            for (int i = 0; i < 6; i++) {
                sb.append(chars.charAt((int) (Math.random() * chars.length())));
            }
        }
        while (shortToLong.containsKey(sb.toString()));

        return sb.toString();
    }
}
}*/