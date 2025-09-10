package com.miku.sec.weatherDemo;


public class test {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();
        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);
        weatherData.setMeasurements(30, 30, 30);
        weatherData.setMeasurements(40, 40, 40);
        weatherData.setMeasurements(50, 50, 50);
    }
}
