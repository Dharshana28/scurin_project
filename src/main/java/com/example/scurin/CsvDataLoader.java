package com.example.scurin;

import com.example.scurin.model.Weather;
import com.example.scurin.repository.WeatherRepository;
import com.opencsv.CSVReader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class CsvDataLoader implements CommandLineRunner {

    private final WeatherRepository repository;

    public CsvDataLoader(WeatherRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {

        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("csv_Reader.csv");

        if (inputStream == null) {
            throw new RuntimeException("csv_Reader.csv not found in resources folder");
        }

        CSVReader reader = new CSVReader(new InputStreamReader(inputStream));
        List<String[]> rows = reader.readAll();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

        for (int i = 1; i < rows.size(); i++) {

            try {

                String[] row = rows.get(i);

                Weather weather = new Weather();

                weather.setDateTime(
                        LocalDateTime.parse(row[0], formatter)
                );

                weather.setWeatherCondition(row[1]);

                weather.setHumidity(parseLongSafe(row[6]));
                weather.setPressure(parseLongSafe(row[8]));
                weather.setTemperature(parseLongSafe(row[11]));

                repository.save(weather);

            } catch (Exception e) {
                System.out.println("Skipping invalid row: " + i);
            }
        }

        reader.close();

        System.out.println("Weather CSV Data Loaded Successfully!");
    }

    private Long parseLongSafe(String value) {
        if (value == null ||
                value.isBlank() ||
                value.equalsIgnoreCase("N/A") ||
                value.equals("-9999")) {
            return 0L;
        }
        return Long.parseLong(value.trim());
    }
}