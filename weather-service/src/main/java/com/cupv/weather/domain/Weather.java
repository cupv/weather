package com.cupv.weather.domain;

import lombok.Builder;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
public class Weather implements Serializable {
    private String city;
    private Double temperature;
    private String description; // Matches the resolved condition text
    private Double humidity;
    private Double windSpeed;
    private LocalDateTime updatedAt; // Timestamp of the data fetch
}