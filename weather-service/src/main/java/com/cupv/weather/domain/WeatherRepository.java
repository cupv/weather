package com.cupv.weather.domain;

import java.util.Optional;

public interface WeatherRepository {
    /**
     * Retrieves weather data for a specific city.
     * Implementation could be an external API client or a Database/Cache.
     */
    Optional<Weather> findByCity(String city);
}