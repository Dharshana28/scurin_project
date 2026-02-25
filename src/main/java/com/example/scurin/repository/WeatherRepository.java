package com.example.scurin.repository;

import com.example.scurin.model.Weather;

import java.time.LocalDateTime;
import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository extends JpaRepository<Weather,Long>{
    List<Weather> findByDateTimeBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}
