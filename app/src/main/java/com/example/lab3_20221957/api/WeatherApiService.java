package com.example.lab3_20221957.api;

import com.example.lab3_20221957.models.ForecastResponse;
import com.example.lab3_20221957.models.Location;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherApiService {
    String BASE_URL = "https://api.weatherapi.com/v1/";
    String API_KEY = "5586a0acd5a345e0b4361158250210";

    // Método GET 1: Búsqueda de locaciones
    @GET("search.json")
    Call<List<Location>> searchLocations(
            @Query("key") String apiKey,
            @Query("q") String query
    );

    // Método GET 2: Pronósticos
    @GET("forecast.json")
    Call<ForecastResponse> getForecast(
            @Query("key") String apiKey,
            @Query("q") String location,
            @Query("days") int days
    );

    // Método GET 3: Pronóstico Futuro
    @GET("future.json")
    Call<ForecastResponse> getFutureForecast(
            @Query("key") String apiKey,
            @Query("q") String location,
            @Query("dt") String date
    );

    // Método GET 4: Historial
    @GET("history.json")
    Call<ForecastResponse> getHistoryForecast(
            @Query("key") String apiKey,
            @Query("q") String location,
            @Query("dt") String date
    );
}
