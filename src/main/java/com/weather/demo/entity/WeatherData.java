package com.weather.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WeatherData {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime datetimeUtc;
    private String conds;
    private Double dewptm;
    private Integer fog;
    private Integer hail;
    private Double heatindexm;
    private Integer hum;
    private Double precipm;
    private Double pressurem;
    private Integer rain;
    private Integer snow;
    private Double tempm;
    private Integer thunder;
    private Integer tornado;
    private Double vism;
    private Double wdird;
    private String wdire;
    private Double wgustm;
    private Double windchillm;
    private Double wspdm;

}
