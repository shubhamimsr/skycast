package com.weatherservice.service.dto;

import com.weatherservice.service.entity.WeatherData;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class WeatherResponse {

    private Long id;
    private String city;
    private String countryCode;
    private Double temperature;
    private Double feelsLike;
    private Double tempMin;
    private Double tempMax;
    private Integer humidity;
    private Integer pressure;
    private Double windSpeed;
    private Integer windDirection;
    private String weatherMain;
    private String weatherDescription;
    private String weatherIconUrl;
    private Integer visibility;
    private Integer cloudiness;
    private LocalDateTime sunrise;
    private LocalDateTime sunset;
    private LocalDateTime fetchedAt;

    public static WeatherResponse from(WeatherData e) {
        return WeatherResponse.builder()
                .id(e.getId())
                .city(e.getCity())
                .countryCode(e.getCountryCode())
                .temperature(e.getTemperature())
                .feelsLike(e.getFeelsLike())
                .tempMin(e.getTempMin())
                .tempMax(e.getTempMax())
                .humidity(e.getHumidity())
                .pressure(e.getPressure())
                .windSpeed(e.getWindSpeed())
                .windDirection(e.getWindDirection())
                .weatherMain(e.getWeatherMain())
                .weatherDescription(e.getWeatherDescription())
                .weatherIconUrl(e.getWeatherIcon() != null
                        ? "https://openweathermap.org/img/wn/" + e.getWeatherIcon() + "@2x.png"
                        : null)
                .visibility(e.getVisibility())
                .cloudiness(e.getCloudiness())
                .sunrise(e.getSunrise())
                .sunset(e.getSunset())
                .fetchedAt(e.getFetchedAt())
                .build();
    }
}