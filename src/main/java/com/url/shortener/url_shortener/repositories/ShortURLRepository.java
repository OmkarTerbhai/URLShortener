package com.url.shortener.url_shortener.repositories;

import com.url.shortener.url_shortener.entities.ShortURL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ShortURLRepository extends JpaRepository<ShortURL, Long> {

    Optional<ShortURL> findByHash(String hash);

    Optional<ShortURL> findByOriginalUrl(String url);
}
