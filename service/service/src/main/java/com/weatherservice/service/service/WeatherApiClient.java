package com.weatherservice.service.service;

import com.weatherservice.service.dto.OpenWeatherResponse;
import com.weatherservice.service.exception.CityNotFoundException;
import com.weatherservice.service.exception.WeatherApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherApiClient {

    private final WebClient weatherWebClient;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.units}")
    private String units;

    public Mono<OpenWeatherResponse> fetchWeatherByCity(String city) {
        log.info("Calling OpenWeatherMap for: {}", city);

        return weatherWebClient.get()
                .uri(uri -> uri
                        .path("/weather")
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .queryParam("units", units)
                        .build())
                .retrieve()
                .bodyToMono(OpenWeatherResponse.class)
                .doOnSuccess(r -> log.info("Received weather data for {}", city))
                .onErrorResume(WebClientResponseException.NotFound.class, ex ->
                        Mono.error(new CityNotFoundException(city)))
                .onErrorResume(WebClientResponseException.Unauthorized.class, ex ->
                        Mono.error(new WeatherApiException(
                                "Invalid API key. Check weather.api.key in application.yml")))
                .onErrorResume(WebClientResponseException.TooManyRequests.class, ex ->
                        Mono.error(new WeatherApiException(
                                "API rate limit exceeded. Please wait before retrying.")))
                .onErrorResume(CityNotFoundException.class, Mono::error)
                .onErrorResume(WeatherApiException.class, Mono::error)
                .onErrorResume(ex ->
                        Mono.error(new WeatherApiException(
                                "Failed to fetch weather for: " + city, ex)));
    }
}