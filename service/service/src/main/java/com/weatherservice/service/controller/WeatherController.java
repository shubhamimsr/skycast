package com.weatherservice.service.controller;

import com.weatherservice.service.dto.WeatherResponse;
import com.weatherservice.service.dto.WeatherSummaryResponse;
import com.weatherservice.service.service.WeatherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/weather")
@RequiredArgsConstructor
@Tag(name = "Weather", description = "Fetch, store and query OpenWeatherMap data")
@CrossOrigin(origins = "http://localhost:3000")
public class WeatherController {

    private final WeatherService weatherService;

    @PostMapping("/fetch")
    @Operation(summary = "Fetch fresh weather for a city and store it")
    public ResponseEntity<WeatherResponse> fetchAndSave(@RequestParam String city) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(weatherService.fetchAndSave(city));
    }

    @GetMapping("/latest")
    @Operation(summary = "Get the latest stored weather for a city")
    public ResponseEntity<WeatherResponse> getLatest(@RequestParam String city) {
        return ResponseEntity.ok(weatherService.getLatest(city));
    }

    @GetMapping("/history")
    @Operation(summary = "Get full weather history for a city")
    public ResponseEntity<List<WeatherSummaryResponse>> getHistory(@RequestParam String city) {
        return ResponseEntity.ok(weatherService.getHistory(city));
    }

    @GetMapping("/history/range")
    @Operation(summary = "Get weather history within a date range")
    public ResponseEntity<List<WeatherSummaryResponse>> getHistoryInRange(
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return ResponseEntity.ok(weatherService.getHistoryInRange(city, from, to));
    }

    @GetMapping("/compare")
    @Operation(summary = "Compare latest weather between two cities")
    public ResponseEntity<List<WeatherResponse>> compare(
            @RequestParam String city1, @RequestParam String city2) {
        return ResponseEntity.ok(weatherService.compareCities(city1, city2));
    }

    @GetMapping("/cities")
    @Operation(summary = "List all tracked cities")
    public ResponseEntity<List<String>> getCities() {
        return ResponseEntity.ok(weatherService.getTrackedCities());
    }

    @GetMapping("/health")
    @Operation(summary = "Health check")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "weather-service",
                "timestamp", LocalDateTime.now().toString()
        ));
    }
}