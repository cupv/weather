package com.cupv.weather.infrastructure.external;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Data                // Generates getters and setters
@Builder             // Enables UserDto.builder().id(1).build()
@NoArgsConstructor   // Required for many JSON serializers (like Jackson)
@AllArgsConstructor  // Required by @Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class VisualCrossingDto {
    private Double queryCost;
    private String resolvedAddress;
    private String timezone;
    private DayData days;
    private HourData hours;
    private DictionaryData dictionaries;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DayData {
        private List<String> datetime;
        private List<Double> tempmax;
        private List<Double> tempmin;
        private List<Double> temp;
        private List<Double> humidity;
        private List<Double> windspeed;
        private List<Integer> conditions; // Index for dictionaries.conditions
        private List<Integer> icon;       // Index for dictionaries.icon
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HourData {
        private List<String> datetime;
        private List<Double> temp;
        private List<Double> feelslike;
        private List<Double> humidity;
        private List<Integer> conditions;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DictionaryData {
        private List<String> conditions;
        private List<String> description;
        private List<String> icon;
    }
}