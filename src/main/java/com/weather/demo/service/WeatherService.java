package com.weather.demo.service;

import com.weather.demo.entity.*;
import com.weather.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class WeatherService {
    @Autowired
    private WeatherRepository repository;
    public List<WeatherData> getWeather(
            LocalDateTime start,
            LocalDateTime end,
            String condition,
            String sortBy,
            String direction) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        Specification<WeatherData> spec = Specification.where(null);
        if (start != null && end != null) {
            spec = spec.and((root, query, cb) ->cb.between(root.get("datetimeUtc"), start, end));
        }
        if (condition != null) {
            spec = spec.and((root, query, cb) ->cb.equal(root.get("conds"), condition));
        }
        return repository.findAll(spec, sort);
    }
    public WeatherData save(WeatherData data) {
        return repository.save(data);
    }
}
