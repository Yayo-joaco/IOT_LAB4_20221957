package com.example.lab3_20221957.models;

import com.google.gson.annotations.SerializedName;

public class Hour {
    @SerializedName("time_epoch")
    private long timeEpoch;

    @SerializedName("time")
    private String time;

    @SerializedName("temp_c")
    private double tempC;

    @SerializedName("temp_f")
    private double tempF;

    @SerializedName("is_day")
    private int isDay;

    @SerializedName("condition")
    private Condition condition;

    @SerializedName("wind_mph")
    private double windMph;

    @SerializedName("wind_kph")
    private double windKph;

    @SerializedName("humidity")
    private int humidity;

    @SerializedName("cloud")
    private int cloud;

    @SerializedName("feelslike_c")
    private double feelslikeC;

    @SerializedName("feelslike_f")
    private double feelslikeF;

    @SerializedName("chance_of_rain")
    private int chanceOfRain;

    @SerializedName("chance_of_snow")
    private int chanceOfSnow;

    // Getters y Setters
    public long getTimeEpoch() { return timeEpoch; }
    public void setTimeEpoch(long timeEpoch) { this.timeEpoch = timeEpoch; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public double getTempC() { return tempC; }
    public void setTempC(double tempC) { this.tempC = tempC; }

    public double getTempF() { return tempF; }
    public void setTempF(double tempF) { this.tempF = tempF; }

    public int getIsDay() { return isDay; }
    public void setIsDay(int isDay) { this.isDay = isDay; }

    public Condition getCondition() { return condition; }
    public void setCondition(Condition condition) { this.condition = condition; }

    public double getWindMph() { return windMph; }
    public void setWindMph(double windMph) { this.windMph = windMph; }

    public double getWindKph() { return windKph; }
    public void setWindKph(double windKph) { this.windKph = windKph; }

    public int getHumidity() { return humidity; }
    public void setHumidity(int humidity) { this.humidity = humidity; }

    public int getCloud() { return cloud; }
    public void setCloud(int cloud) { this.cloud = cloud; }

    public double getFeelslikeC() { return feelslikeC; }
    public void setFeelslikeC(double feelslikeC) { this.feelslikeC = feelslikeC; }

    public double getFeelslikeF() { return feelslikeF; }
    public void setFeelslikeF(double feelslikeF) { this.feelslikeF = feelslikeF; }

    public int getChanceOfRain() { return chanceOfRain; }
    public void setChanceOfRain(int chanceOfRain) { this.chanceOfRain = chanceOfRain; }

    public int getChanceOfSnow() { return chanceOfSnow; }
    public void setChanceOfSnow(int chanceOfSnow) { this.chanceOfSnow = chanceOfSnow; }
}
