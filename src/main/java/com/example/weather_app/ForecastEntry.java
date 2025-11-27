package com.example.weather_app;

public class ForecastEntry {
    private String dateTime;
    private double temp;
    private int humidity;

    public ForecastEntry(String dateTime, double temp, int humidity) {
        this.dateTime = dateTime;
        this.temp = temp;
        this.humidity = humidity;
    }

    public String getDateTime() {
        return dateTime;
    }

    public double getTemp() {
        return temp;
    }

    public int getHumidity() {
        return humidity;
    }
}
