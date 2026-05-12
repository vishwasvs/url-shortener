package UrlShortner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import UrlShortner.dto.CreatedShortUrlRequest;
import UrlShortner.repository.UrlRepository;
import UrlShortner.util.ShortCodeUtil;
import lombok.RequiredArgsConstructor;
import UrlShortner.entity.Url;
import java.time.Duration;

@Service
@RequiredArgsConstructor
public class UrlService {

    @Autowired
    UrlRepository urlRepo;

    @Autowired
    RedisTemplate<String, String> redisTemplate;
    
    public String createShortUrl(CreatedShortUrlRequest request)
    {
         Url url = Url.builder()
                        .longUrl(request.getLongUrl())          //
                        .expirationTime(request.getExpirationTime())
                        .build();

            //saving originalurl, expiration time
            url = urlRepo.save(url);

            //converting longurl into short using base62
            String shortUrl = ShortCodeUtil.encode(url.getId());

            //updating shorturl with encoded short url
            url.setShortUrl(shortUrl);

            //saving short url
            urlRepo.save(url);

        return shortUrl;
    }

    public String getOriginalUrl(String shortUrl)
    {
        // 1. CHECK CACHE
        String cachedUrl =redisTemplate.opsForValue().get(shortUrl);

        if(cachedUrl != null)
        {
            System.out.println("CACHE HIT");
            return cachedUrl;
        }

        System.out.println("CACHE MISS");

        // 2. DB QUERY
        Url url = urlRepo.findByshortUrl(shortUrl)
                        .orElseThrow(() ->
                        new RuntimeException("URL not found"));

        // 3. STORE IN CACHE
        redisTemplate.opsForValue().set(shortUrl, url.getLongUrl(), Duration.ofMinutes(1));

        // 4. RETURN
        return url.getLongUrl();
    }

}
