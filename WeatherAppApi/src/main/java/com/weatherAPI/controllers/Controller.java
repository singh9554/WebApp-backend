package com.weatherAPI.controllers;

import com.weatherAPI.DTO.WeatherForecast;
import com.weatherAPI.DTO.WeatherResponse;
import com.weatherAPI.Services.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class Controller {

    @Autowired
    WebService service;


    @GetMapping("/my/{city}")
    public WeatherResponse  getWeatherUpdate(@PathVariable String city){
         return service.getData(city);
    }
    @GetMapping("/forecast")
    public WeatherForecast getWeatherForecast(@RequestParam String city, @RequestParam int days){
        return service.getForecast(city, days);
    }
}
