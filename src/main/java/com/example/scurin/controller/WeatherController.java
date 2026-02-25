package com.example.scurin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.*;

import com.example.scurin.model.Weather;
import com.example.scurin.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    
    private final WeatherService weatherService;

    public WeatherController (WeatherService weatherService){
        this.weatherService = weatherService;
    }

    @GetMapping("/date/{date}")
    public List<Weather> getByDate(@PathVariable String date) {
        return weatherService.getByDate(LocalDate.parse(date));
    }
}
