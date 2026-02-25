package com.example.scurin.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_details")
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Column(name = "weather_condition", nullable = false)
    private String weatherCondition;

    @Column(nullable = false)
    private Long temperature;

    @Column(nullable = false)
    private Long humidity;

    @Column(nullable = false)
    private Long pressure;

    public Long getId() { return id; }

    public LocalDateTime getDateTime() { return dateTime; }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getWeatherCondition() { return weatherCondition; }

    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public Long getTemperature() { return temperature; }

    public void setTemperature(Long temperature) {
        this.temperature = temperature;
    }

    public Long getHumidity() { return humidity; }

    public void setHumidity(Long humidity) {
        this.humidity = humidity;
    }

    public Long getPressure() { return pressure; }

    public void setPressure(Long pressure) {
        this.pressure = pressure;
    }
}