package com.weatherAPI.DTO;

public class WeatherResponse{
    private String city;
    private String region;
    private String country;
    private String conditions;
    private double Temperature;

    public WeatherResponse() {
    }

    public WeatherResponse(String city, String region, String country, String conditions, double temperature) {
        this.city = city;
        this.region = region;
        this.country = country;
        this.conditions = conditions;
        Temperature = temperature;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getConditions() {
        return conditions;
    }

    public void setConditions(String conditions) {
        this.conditions = conditions;
    }

    public double getTemperature() {
        return Temperature;
    }

    public void setTemperature(double temperature) {
        Temperature = temperature;
    }
}
