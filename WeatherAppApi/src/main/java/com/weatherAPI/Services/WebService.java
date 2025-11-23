package com.weatherAPI.Services;
import java.util.ArrayList;
import java.util.List;
import com.weatherAPI.DTO.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.forecast.url}")
    private String apiForecastUrl;

    private RestTemplate restTemplate = new RestTemplate();
    public String test(){
        return "Good";
    }

     public WeatherResponse getData(String city){

        String url = apiUrl+"?key="+apiKey+"&q="+city;

        Root response = restTemplate.getForObject(url, Root.class);
        WeatherResponse weatherResponse = new WeatherResponse();

        weatherResponse.setCity(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        weatherResponse.setConditions(response.getCurrent().getCondition().getText());
        weatherResponse.setTemperature(response.getCurrent().temp_c);

        return weatherResponse;
     }
public WeatherForecast getForecast(String city, int days){

        WeatherResponse weatherResponse = getData(city);
        WeatherForecast weatherForecast = new WeatherForecast();
        weatherForecast.setWeatherResponse(weatherResponse);
        List<DayTemp> daylist = new ArrayList<>();
        String url = apiForecastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiResponse = restTemplate.getForObject(url, Root.class);
       Forecast forecast = apiResponse.getForecast();
       ArrayList<Forecastday> forecastDay =  forecast.getForecastday();

       for(Forecastday rs : forecastDay){
           DayTemp dayTemp = new DayTemp();
           dayTemp.setDate(rs.getDate());
           dayTemp.setMinTemp(rs.getDay().mintemp_c);
           dayTemp.setAvgTemp(rs.getDay().avgtemp_c);
           dayTemp.setMaxTemp(rs.getDay().maxtemp_c);

           daylist.add(dayTemp);
       }
       weatherForecast.setDaytemp(daylist);
       return weatherForecast;
}
}
