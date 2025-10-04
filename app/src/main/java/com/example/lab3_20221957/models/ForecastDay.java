package com.example.lab3_20221957.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ForecastDay {
    @SerializedName("date")
    private String date;

    @SerializedName("date_epoch")
    private long dateEpoch;

    @SerializedName("day")
    private Day day;

    @SerializedName("hour")
    private List<Hour> hour;

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public long getDateEpoch() { return dateEpoch; }
    public void setDateEpoch(long dateEpoch) { this.dateEpoch = dateEpoch; }

    public Day getDay() { return day; }
    public void setDay(Day day) { this.day = day; }

    public List<Hour> getHour() { return hour; }
    public void setHour(List<Hour> hour) { this.hour = hour; }
}
