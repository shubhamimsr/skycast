package com.weatherservice.service.service;

import com.weatherservice.service.dto.OpenWeatherResponse;
import com.weatherservice.service.dto.WeatherResponse;
import com.weatherservice.service.entity.WeatherData;
import com.weatherservice.service.exception.CityNotFoundException;
import com.weatherservice.service.repository.WeatherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock WeatherApiClient weatherApiClient;
    @Mock WeatherRepository weatherRepository;
    @InjectMocks WeatherService weatherService;

    private OpenWeatherResponse mockApiResponse;
    private WeatherData mockEntity;

    @BeforeEach
    void setUp() {
        mockApiResponse = new OpenWeatherResponse();
        mockApiResponse.setName("Mumbai");

        var main = new OpenWeatherResponse.Main();
        main.setTemp(32.5); main.setFeelsLike(35.0);
        main.setTempMin(28.0); main.setTempMax(35.0);
        main.setHumidity(80); main.setPressure(1012);
        mockApiResponse.setMain(main);

        var wind = new OpenWeatherResponse.Wind();
        wind.setSpeed(5.2); wind.setDeg(180);
        mockApiResponse.setWind(wind);

        var weather = new OpenWeatherResponse.Weather();
        weather.setMain("Clouds");
        weather.setDescription("scattered clouds");
        weather.setIcon("03d");
        mockApiResponse.setWeather(List.of(weather));

        var sys = new OpenWeatherResponse.Sys();
        sys.setCountry("IN");
        sys.setSunrise(1700000000L); sys.setSunset(1700043600L);
        mockApiResponse.setSys(sys);

        var clouds = new OpenWeatherResponse.Clouds();
        clouds.setAll(40);
        mockApiResponse.setClouds(clouds);
        mockApiResponse.setVisibility(10000);

        mockEntity = WeatherData.builder()
                .id(1L).city("Mumbai").countryCode("IN")
                .temperature(32.5).feelsLike(35.0).humidity(80).windSpeed(5.2)
                .weatherMain("Clouds").weatherDescription("scattered clouds")
                .weatherIcon("03d").fetchedAt(LocalDateTime.now())
                .createdAt(LocalDateTime.now()).build();
    }

    @Test
    @DisplayName("fetchAndSave — happy path")
    void fetchAndSave_success() {
        when(weatherApiClient.fetchWeatherByCity("Mumbai"))
                .thenReturn(Mono.just(mockApiResponse));
        when(weatherRepository.save(any(WeatherData.class)))
                .thenReturn(mockEntity);

        WeatherResponse result = weatherService.fetchAndSave("Mumbai");

        assertThat(result.getCity()).isEqualTo("Mumbai");
        assertThat(result.getTemperature()).isEqualTo(32.5);
        verify(weatherRepository).save(any(WeatherData.class));
    }

    @Test
    @DisplayName("fetchAndSave — blank city throws IllegalArgumentException")
    void fetchAndSave_blankCity() {
        assertThatThrownBy(() -> weatherService.fetchAndSave("  "))
                .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(weatherApiClient);
    }

    @Test
    @DisplayName("fetchAndSave — unknown city throws CityNotFoundException")
    void fetchAndSave_unknownCity() {
        when(weatherApiClient.fetchWeatherByCity("Ghost"))
                .thenReturn(Mono.error(new CityNotFoundException("Ghost")));
        assertThatThrownBy(() -> weatherService.fetchAndSave("Ghost"))
                .isInstanceOf(CityNotFoundException.class);
        verify(weatherRepository, never()).save(any());
    }

    @Test
    @DisplayName("getLatest — returns response when found")
    void getLatest_found() {
        when(weatherRepository.findTopByCityIgnoreCaseOrderByFetchedAtDesc("Mumbai"))
                .thenReturn(Optional.of(mockEntity));
        assertThat(weatherService.getLatest("Mumbai").getCity()).isEqualTo("Mumbai");
    }

    @Test
    @DisplayName("getLatest — throws when not found")
    void getLatest_notFound() {
        when(weatherRepository.findTopByCityIgnoreCaseOrderByFetchedAtDesc("Ghost"))
                .thenReturn(Optional.empty());
        assertThatThrownBy(() -> weatherService.getLatest("Ghost"))
                .isInstanceOf(CityNotFoundException.class);
    }

    @Test
    @DisplayName("getHistoryInRange — throws if from is after to")
    void getHistoryInRange_invalidRange() {
        LocalDateTime from = LocalDateTime.now();
        assertThatThrownBy(() ->
                weatherService.getHistoryInRange("Mumbai", from, from.minusDays(1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("getTrackedCities — returns list from repository")
    void getTrackedCities() {
        when(weatherRepository.findAllTrackedCities())
                .thenReturn(List.of("London", "Mumbai"));
        assertThat(weatherService.getTrackedCities()).containsExactly("London", "Mumbai");
    }
}