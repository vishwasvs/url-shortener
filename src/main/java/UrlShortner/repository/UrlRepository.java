package UrlShortner.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import UrlShortner.entity.Url;

public interface UrlRepository extends JpaRepository<Url, Long> {

    Optional<Url> findByshortUrl(String shortUrl);

}