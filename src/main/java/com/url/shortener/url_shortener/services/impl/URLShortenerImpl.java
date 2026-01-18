package com.url.shortener.url_shortener.services.impl;

import com.url.shortener.url_shortener.dtos.ShortURLDTO;
import com.url.shortener.url_shortener.dtos.ShortURLResDTO;
import com.url.shortener.url_shortener.entities.ShortURL;
import com.url.shortener.url_shortener.repositories.ShortURLRepository;
import com.url.shortener.url_shortener.services.URLShortenerService;
import com.url.shortener.url_shortener.utils.UrlHashUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class URLShortenerImpl implements URLShortenerService {

    @Autowired
    ShortURLRepository shortURLRepository;

    @Override
    public ShortURLResDTO shorten(ShortURLDTO dto) {
        String originalURL = dto.url();
        String hashUrl = UrlHashUtil.hashUrl(originalURL);

        ShortURL shortURL = ShortURL.builder()
                            .hash(hashUrl)
                            .shortUrl("https://localhost:8080/" + hashUrl)
                            .originalUrl(originalURL)
                            .build();

        shortURLRepository.saveAndFlush(shortURL);

        return new ShortURLResDTO(originalURL, "https://localhost:8080/" + hashUrl);
    }

    @Override
    public ShortURLResDTO getURLByHash(String hash) {
        Optional<ShortURL> shortURL = shortURLRepository.findByHash(hash);
        return new ShortURLResDTO(shortURL.get().getOriginalUrl(), shortURL.get().getShortUrl());
    }

    @Override
    public ShortURLResDTO getShortURL(String hashedUrl) {
        Optional<ShortURL> shortURL = shortURLRepository.findByShortUrl(hashedUrl);
        return new ShortURLResDTO(shortURL.get().getOriginalUrl(), shortURL.get().getShortUrl());
    }
}
