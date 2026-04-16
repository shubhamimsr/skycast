package com.weatherservice.service.controller;

import com.weatherservice.service.dto.WeatherResponse;
import com.weatherservice.service.dto.WeatherSummaryResponse;
import com.weatherservice.service.exception.CityNotFoundException;
import com.weatherservice.service.service.WeatherService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WeatherController.class)
class WeatherControllerTest {

    @Autowired MockMvc mockMvc;
    @MockBean  WeatherService weatherService;

    private WeatherResponse mockResponse() {
        return WeatherResponse.builder()
                .id(1L).city("Mumbai").countryCode("IN")
                .temperature(32.5).weatherMain("Clouds")
                .fetchedAt(LocalDateTime.now()).build();
    }

    @Test @DisplayName("POST /fetch — 201 created")
    void fetch_201() throws Exception {
        when(weatherService.fetchAndSave("Mumbai")).thenReturn(mockResponse());
        mockMvc.perform(post("/api/v1/weather/fetch").param("city", "Mumbai"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.city").value("Mumbai"));
    }

    @Test @DisplayName("POST /fetch — missing param → 400")
    void fetch_missingParam() throws Exception {
        mockMvc.perform(post("/api/v1/weather/fetch"))
                .andExpect(status().isBadRequest());
    }

    @Test @DisplayName("GET /latest — 200 ok")
    void latest_200() throws Exception {
        when(weatherService.getLatest("Mumbai")).thenReturn(mockResponse());
        mockMvc.perform(get("/api/v1/weather/latest").param("city", "Mumbai"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.temperature").value(32.5));
    }

    @Test @DisplayName("GET /latest — unknown city → 404")
    void latest_404() throws Exception {
        when(weatherService.getLatest("Ghost"))
                .thenThrow(new CityNotFoundException("Ghost"));
        mockMvc.perform(get("/api/v1/weather/latest").param("city", "Ghost"))
                .andExpect(status().isNotFound());
    }

    @Test @DisplayName("GET /cities — 200 with list")
    void cities_200() throws Exception {
        when(weatherService.getTrackedCities()).thenReturn(List.of("Mumbai", "London"));
        mockMvc.perform(get("/api/v1/weather/cities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("Mumbai"));
    }

    @Test @DisplayName("GET /health — status UP")
    void health_200() throws Exception {
        mockMvc.perform(get("/api/v1/weather/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}