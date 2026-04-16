package com.weatherservice.service.repository;

import com.weatherservice.service.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherData, Long> {

    Optional<WeatherData> findTopByCityIgnoreCaseOrderByFetchedAtDesc(String city);

    List<WeatherData> findByCityIgnoreCaseOrderByFetchedAtDesc(String city);

    @Query("""
        SELECT w FROM WeatherData w
        WHERE LOWER(w.city) = LOWER(:city)
          AND w.fetchedAt BETWEEN :from AND :to
        ORDER BY w.fetchedAt DESC
    """)
    List<WeatherData> findByCityAndDateRange(
            @Param("city") String city,
            @Param("from") LocalDateTime from,
            @Param("to")   LocalDateTime to
    );

    @Query("SELECT DISTINCT w.city FROM WeatherData w ORDER BY w.city")
    List<String> findAllTrackedCities();

    void deleteByFetchedAtBefore(LocalDateTime cutoff);
}