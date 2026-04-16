package com.weatherservice.service.service;

import com.weatherservice.service.dto.OpenWeatherResponse;
import com.weatherservice.service.dto.WeatherResponse;
import com.weatherservice.service.dto.WeatherSummaryResponse;
import com.weatherservice.service.entity.WeatherData;
import com.weatherservice.service.exception.CityNotFoundException;
import com.weatherservice.service.repository.WeatherRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherApiClient weatherApiClient;
    private final WeatherRepository weatherRepository;

    @Transactional
    public WeatherResponse fetchAndSave(String city) {
        if (city == null || city.isBlank())
            throw new IllegalArgumentException("City name must not be blank");

        OpenWeatherResponse raw = weatherApiClient
                .fetchWeatherByCity(city.trim()).block();

        if (raw == null) throw new CityNotFoundException(city);

        WeatherData saved = weatherRepository.save(mapToEntity(raw));
        log.info("Saved weather id={} city={}", saved.getId(), saved.getCity());
        return WeatherResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public WeatherResponse getLatest(String city) {
        return weatherRepository
                .findTopByCityIgnoreCaseOrderByFetchedAtDesc(city)
                .map(WeatherResponse::from)
                .orElseThrow(() -> new CityNotFoundException(city));
    }

    @Transactional(readOnly = true)
    public List<WeatherSummaryResponse> getHistory(String city) {
        List<WeatherData> records =
                weatherRepository.findByCityIgnoreCaseOrderByFetchedAtDesc(city);
        if (records.isEmpty()) throw new CityNotFoundException(city);
        return records.stream().map(WeatherSummaryResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<WeatherSummaryResponse> getHistoryInRange(
            String city, LocalDateTime from, LocalDateTime to) {
        if (from.isAfter(to))
            throw new IllegalArgumentException("'from' date must be before 'to' date");
        return weatherRepository.findByCityAndDateRange(city, from, to)
                .stream().map(WeatherSummaryResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<WeatherResponse> compareCities(String city1, String city2) {
        return List.of(getLatest(city1), getLatest(city2));
    }

    @Transactional(readOnly = true)
    public List<String> getTrackedCities() {
        return weatherRepository.findAllTrackedCities();
    }

    @Transactional
    public void deleteOlderThan(LocalDateTime cutoff) {
        weatherRepository.deleteByFetchedAtBefore(cutoff);
        log.info("Deleted records older than {}", cutoff);
    }

    // ── mapping ──────────────────────────────────────────────────────────────

    private WeatherData mapToEntity(OpenWeatherResponse r) {
        var w = (r.getWeather() != null && !r.getWeather().isEmpty())
                ? r.getWeather().get(0) : null;
        return WeatherData.builder()
                .city(r.getName())
                .countryCode(r.getSys() != null ? r.getSys().getCountry() : null)
                .temperature(r.getMain().getTemp())
                .feelsLike(r.getMain().getFeelsLike())
                .tempMin(r.getMain().getTempMin())
                .tempMax(r.getMain().getTempMax())
                .humidity(r.getMain().getHumidity())
                .pressure(r.getMain().getPressure())
                .windSpeed(r.getWind() != null ? r.getWind().getSpeed() : null)
                .windDirection(r.getWind() != null ? r.getWind().getDeg() : null)
                .weatherMain(w != null ? w.getMain() : null)
                .weatherDescription(w != null ? w.getDescription() : null)
                .weatherIcon(w != null ? w.getIcon() : null)
                .visibility(r.getVisibility())
                .cloudiness(r.getClouds() != null ? r.getClouds().getAll() : null)
                .sunrise(toLocalDateTime(r.getSys() != null ? r.getSys().getSunrise() : null))
                .sunset(toLocalDateTime(r.getSys() != null ? r.getSys().getSunset() : null))
                .fetchedAt(LocalDateTime.now())
                .build();
    }

    private LocalDateTime toLocalDateTime(Long unix) {
        if (unix == null) return null;
        return Instant.ofEpochSecond(unix)
                .atZone(ZoneId.systemDefault()).toLocalDateTime();
    }
}