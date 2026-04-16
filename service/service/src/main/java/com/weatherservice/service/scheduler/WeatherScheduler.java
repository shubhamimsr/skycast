package com.weatherservice.service.scheduler;

import com.weatherservice.service.config.WeatherApiProperties;
import com.weatherservice.service.service.WeatherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherScheduler {

    private final WeatherService weatherService;
    private final WeatherApiProperties weatherApiProperties;

    @Scheduled(cron = "${scheduler.weather.cron}")
    public void refreshDefaultCities() {
        log.info("=== Weather refresh started at {} ===", LocalDateTime.now());
        weatherApiProperties.getDefaultCities().forEach(city -> {
            try {
                var result = weatherService.fetchAndSave(city);
                log.info("Refreshed {} → {}°C, {}",
                        city, result.getTemperature(), result.getWeatherDescription());
            } catch (Exception ex) {
                log.error("Failed to refresh {}: {}", city, ex.getMessage());
            }
        });
        log.info("=== Weather refresh completed ===");
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void cleanupOldRecords() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(7);
        log.info("Running daily cleanup — removing records before {}", cutoff);
        weatherService.deleteOlderThan(cutoff);
    }
}