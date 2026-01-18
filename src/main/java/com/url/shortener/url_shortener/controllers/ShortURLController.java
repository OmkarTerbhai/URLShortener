package com.url.shortener.url_shortener.controllers;

import com.url.shortener.url_shortener.dtos.ShortURLDTO;
import com.url.shortener.url_shortener.dtos.ShortURLResDTO;
import com.url.shortener.url_shortener.services.impl.URLShortenerImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;

@RestController
@RequestMapping("/")
public class ShortURLController {

    @Autowired
    private URLShortenerImpl urlShortener;

    // Create a short URL
    @PostMapping("/shorten")
    public ResponseEntity<ShortURLResDTO> shorten(@RequestBody ShortURLDTO dto) {
        ShortURLResDTO res = urlShortener.shorten(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    // Redirect to original URL by hash (returns 302)
    @GetMapping("/{hash}")
    public ResponseEntity<?> redirectToOriginal(@PathVariable String hash) {
        try {
            ShortURLResDTO res = urlShortener.getURLByHash(hash);
            return new ResponseEntity<>(res, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Resolve a full short URL to its mapping (redirect to original URL)
    @GetMapping("/resolve")
    @CrossOrigin(origins = "*")
    public ResponseEntity<?> resolveByShortUrl(@RequestParam("shortUrl") String shortUrl) {
        try {
            ShortURLResDTO res = urlShortener.getShortURL(shortUrl);

            return new ResponseEntity<>(res, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
