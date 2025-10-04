package com.example.lab3_20221957.models;

import com.google.gson.annotations.SerializedName;

public class ForecastResponse {
    @SerializedName("location")
    private LocationDetail location;

    @SerializedName("forecast")
    private Forecast forecast;

    public LocationDetail getLocation() { return location; }
    public void setLocation(LocationDetail location) { this.location = location; }

    public Forecast getForecast() { return forecast; }
    public void setForecast(Forecast forecast) { this.forecast = forecast; }
}
