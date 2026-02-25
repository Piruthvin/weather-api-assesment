package com.weather.demo.config;

import com.weather.demo.entity.*;
import com.weather.demo.repository.*;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
@Component
public class CSVLoader {
    @Autowired
    private WeatherRepository repository;
    @PostConstruct
    public void loadCSV() throws Exception {
        BufferedReader br=new BufferedReader(new InputStreamReader(new ClassPathResource("weather.csv").getInputStream()));
        String line;
        br.readLine(); 
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");
        while ((line = br.readLine()) != null) {
            String[] data=line.split(",", -1);
            if (data.length<20) {
                System.out.println("Skippingrow(invalid):"+line);
                continue;
            }
            WeatherData wd=new WeatherData();
            wd.setDatetimeUtc(LocalDateTime.parse(data[0], formatter));
            wd.setConds(data[1]);
            wd.setDewptm(parseDouble(data[2]));
            wd.setFog(parseInt(data[3]));
            wd.setHail(parseInt(data[4]));
            wd.setHeatindexm(parseDouble(data[5]));
            wd.setHum(parseInt(data[6]));
            wd.setPrecipm(parseDouble(data[7]));
            wd.setPressurem(parseDouble(data[8]));
            wd.setRain(parseInt(data[9]));
            wd.setSnow(parseInt(data[10]));
            wd.setTempm(parseDouble(data[11]));
            wd.setThunder(parseInt(data[12]));
            wd.setTornado(parseInt(data[13]));
            wd.setVism(parseDouble(data[14]));
            wd.setWdird(parseDouble(data[15]));
            wd.setWdire(data[16]);
            wd.setWgustm(parseDouble(data[17]));
            wd.setWindchillm(parseDouble(data[18]));
            wd.setWspdm(parseDouble(data[19]));
            repository.save(wd);
        }
    }
    private Double parseDouble(String value) {
        if (value == null || value.isBlank() || value.equalsIgnoreCase("N/A")) {
            return null;
        }
        return Double.parseDouble(value);
    }
    private Integer parseInt(String value) {
        if (value == null || value.isBlank() || value.equalsIgnoreCase("N/A")) {
            return null;
        }
        return Integer.parseInt(value);
    }
}
