package com.weather.demo.repository;

import com.weather.demo.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface WeatherRepository 
        extends JpaRepository<WeatherData, Long>, 
                JpaSpecificationExecutor<WeatherData> {
}
