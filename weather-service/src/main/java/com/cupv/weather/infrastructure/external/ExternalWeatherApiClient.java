package com.cupv.weather.infrastructure.external;

import com.cupv.weather.domain.Weather;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Component
public class ExternalWeatherApiClient {

    private final RestClient restClient;
    private final String apiKey;

    public ExternalWeatherApiClient(RestClient.Builder builder, @Value("${weather.api.key}") String apiKey) {
        this.restClient = builder
                .baseUrl("https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/")
                .build();
        this.apiKey = apiKey;
    }

    public Weather fetchFromApi(String city) {
        // Fetching with contentType=json as per the Visual Crossing columnar format
        VisualCrossingDto response = restClient.get()
                .uri("/{city}?key={key}&contentType=json&unitGroup=metric", city, apiKey)
                .retrieve()
                .body(VisualCrossingDto.class);

        if (response == null) {
            throw new RuntimeException("Failed to retrieve weather data for: " + city);
        }

        return mapToDomain(response);
    }

    private Weather mapToDomain(VisualCrossingDto dto) {

        Weather weather = new Weather();

        return weather;
    }

}