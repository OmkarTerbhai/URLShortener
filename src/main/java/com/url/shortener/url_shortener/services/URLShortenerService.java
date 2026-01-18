package com.url.shortener.url_shortener.services;

import com.url.shortener.url_shortener.dtos.ShortURLDTO;
import com.url.shortener.url_shortener.dtos.ShortURLResDTO;

public interface URLShortenerService {

    ShortURLResDTO shorten(ShortURLDTO dto);

    ShortURLResDTO getURLByHash(String hash);

    ShortURLResDTO getShortURL(String url);
}
