package com.weather.demo.controller;

import com.weather.demo.entity.*;
import com.weather.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherService service;
    @GetMapping
    public List<WeatherData> getWeather(
            @RequestParam(required = false) LocalDateTime start,
            @RequestParam(required = false) LocalDateTime end,
            @RequestParam(required = false) String condition,
            @RequestParam(defaultValue = "datetimeUtc") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return service.getWeather(start, end, condition, sortBy, direction);
    }
}