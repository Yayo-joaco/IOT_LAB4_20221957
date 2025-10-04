package com.example.lab3_20221957.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Forecast {
    @SerializedName("forecastday")
    private List<ForecastDay> forecastday;

    public List<ForecastDay> getForecastday() { return forecastday; }
    public void setForecastday(List<ForecastDay> forecastday) { this.forecastday = forecastday; }
}
