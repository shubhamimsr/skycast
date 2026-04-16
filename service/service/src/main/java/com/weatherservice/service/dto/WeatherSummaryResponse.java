package com.weatherservice.service.dto;

import com.weatherservice.service.entity.WeatherData;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class WeatherSummaryResponse {

    private Long id;
    private String city;
    private String countryCode;
    private Double temperature;
    private String weatherMain;
    private String weatherDescription;
    private Integer humidity;
    private Double windSpeed;
    private LocalDateTime fetchedAt;

    public static WeatherSummaryResponse from(WeatherData e) {
        return WeatherSummaryResponse.builder()
                .id(e.getId())
                .city(e.getCity())
                .countryCode(e.getCountryCode())
                .temperature(e.getTemperature())
                .weatherMain(e.getWeatherMain())
                .weatherDescription(e.getWeatherDescription())
                .humidity(e.getHumidity())
                .windSpeed(e.getWindSpeed())
                .fetchedAt(e.getFetchedAt())
                .build();
    }
}