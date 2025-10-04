package com.example.lab3_20221957.models;

import com.google.gson.annotations.SerializedName;

public class Day {
    @SerializedName("maxtemp_c")
    private double maxtempC;

    @SerializedName("maxtemp_f")
    private double maxtempF;

    @SerializedName("mintemp_c")
    private double mintempC;

    @SerializedName("mintemp_f")
    private double mintempF;

    @SerializedName("avgtemp_c")
    private double avgtempC;

    @SerializedName("avgtemp_f")
    private double avgtempF;

    @SerializedName("maxwind_mph")
    private double maxwindMph;

    @SerializedName("maxwind_kph")
    private double maxwindKph;

    @SerializedName("totalprecip_mm")
    private double totalprecipMm;

    @SerializedName("totalprecip_in")
    private double totalprecipIn;

    @SerializedName("avghumidity")
    private double avghumidity;

    @SerializedName("condition")
    private Condition condition;

    // Getters y Setters
    public double getMaxtempC() { return maxtempC; }
    public void setMaxtempC(double maxtempC) { this.maxtempC = maxtempC; }

    public double getMaxtempF() { return maxtempF; }
    public void setMaxtempF(double maxtempF) { this.maxtempF = maxtempF; }

    public double getMintempC() { return mintempC; }
    public void setMintempC(double mintempC) { this.mintempC = mintempC; }

    public double getMintempF() { return mintempF; }
    public void setMintempF(double mintempF) { this.mintempF = mintempF; }

    public double getAvgtempC() { return avgtempC; }
    public void setAvgtempC(double avgtempC) { this.avgtempC = avgtempC; }

    public double getAvgtempF() { return avgtempF; }
    public void setAvgtempF(double avgtempF) { this.avgtempF = avgtempF; }

    public double getMaxwindMph() { return maxwindMph; }
    public void setMaxwindMph(double maxwindMph) { this.maxwindMph = maxwindMph; }

    public double getMaxwindKph() { return maxwindKph; }
    public void setMaxwindKph(double maxwindKph) { this.maxwindKph = maxwindKph; }

    public double getTotalprecipMm() { return totalprecipMm; }
    public void setTotalprecipMm(double totalprecipMm) { this.totalprecipMm = totalprecipMm; }

    public double getTotalprecipIn() { return totalprecipIn; }
    public void setTotalprecipIn(double totalprecipIn) { this.totalprecipIn = totalprecipIn; }

    public double getAvghumidity() { return avghumidity; }
    public void setAvghumidity(double avghumidity) { this.avghumidity = avghumidity; }

    public Condition getCondition() { return condition; }
    public void setCondition(Condition condition) { this.condition = condition; }
}
