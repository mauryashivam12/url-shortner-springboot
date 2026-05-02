package com.urlshortner.controller;

import com.urlshortner.dto.ShortenRequest;
import com.urlshortner.dto.ShortenResponse;
import com.urlshortner.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    // POST /api/urls → create a short URL
    @PostMapping("/api/urls")
    public ResponseEntity<ShortenResponse> shorten(
            @Valid @RequestBody ShortenRequest request) {
        ShortenResponse response = urlService.createShortUrl(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET /{shortCode} → redirect to original URL
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        String originalUrl = urlService.resolveUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, originalUrl)
                .build();
    }

    // GET /api/urls/{shortCode}/stats → see click count, expiry etc.
    @GetMapping("/api/urls/{shortCode}/stats")
    public ResponseEntity<ShortenResponse> getStats(@PathVariable String shortCode) {
        return ResponseEntity.ok(urlService.getStats(shortCode));
    }

    // GET /api/urls → list all short URLs
    @GetMapping("/api/urls")
    public ResponseEntity<List<ShortenResponse>> getAllUrls() {
        return ResponseEntity.ok(urlService.getAllUrls());
    }

    // DELETE /api/urls/{shortCode} → delete a short URL
    @DeleteMapping("/api/urls/{shortCode}")
    public ResponseEntity<String> deleteUrl(@PathVariable String shortCode) {
        urlService.deleteUrl(shortCode);
        return ResponseEntity.ok("Deleted successfully.");
    }

}
