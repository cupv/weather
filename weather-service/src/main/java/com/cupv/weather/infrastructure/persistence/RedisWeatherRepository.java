package com.cupv.weather.infrastructure.persistence;

import com.cupv.weather.domain.Weather;
import com.cupv.weather.domain.WeatherRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import com.cupv.weather.infrastructure.external.ExternalWeatherApiClient;

@Repository
@RequiredArgsConstructor
public class RedisWeatherRepository implements WeatherRepository {

    private final ExternalWeatherApiClient externalClient;

    public RedisWeatherRepository(ExternalWeatherApiClient externalClient) {
        this.externalClient = externalClient;
    }

    @Override
    @Cacheable(value = "weather", key = "#city")
    public Optional<Weather> findByCity(String city) {
        // Logic: Spring checks Redis first. If not found, it executes this method.
        return Optional.ofNullable(externalClient.fetchFromApi(city));
    }
}