package UrlShortner.controller;

import java.net.URI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import UrlShortner.dto.CreatedShortUrlRequest;
import UrlShortner.dto.CreatedShortUrlResponse;
import UrlShortner.service.UrlService;
import org.springframework.beans.factory.annotation.Value;


@RestController
public class UrlController {

    @Autowired
    UrlService urlService;

    @Value("${server.port}")
    private String port;

    @GetMapping("/instance")
    public String instance() {
        return "Running on " + port;
    }


    @PostMapping("/urls")
    public CreatedShortUrlResponse createShortUrlResponse(@RequestBody CreatedShortUrlRequest request)
    {
        String shortCode = urlService.createShortUrl(request);
        return new CreatedShortUrlResponse(shortCode);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {

        if(shortUrl.equals("favicon.ico")) {
            return ResponseEntity.notFound().build();
        }

        String originalUrl = urlService.getOriginalUrl(shortUrl);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

}
