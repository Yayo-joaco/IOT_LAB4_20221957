package com.example.lab3_20221957.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.lab3_20221957.R;
import com.example.lab3_20221957.models.ForecastDay;

import java.util.ArrayList;
import java.util.List;

public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder> {

    private List<ForecastDay> forecastDays = new ArrayList<>();
    private String locationName = "";
    private int locationId = -1;

    public void setForecastDays(List<ForecastDay> forecastDays, String locationName, int locationId) {
        this.forecastDays = forecastDays;
        this.locationName = locationName;
        this.locationId = locationId;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_forecast, parent, false);
        return new ForecastViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
        ForecastDay forecastDay = forecastDays.get(position);
        holder.bind(forecastDay, locationName, locationId);
    }

    @Override
    public int getItemCount() {
        return forecastDays.size();
    }

    static class ForecastViewHolder extends RecyclerView.ViewHolder {
        private TextView tvLocationName, tvForecastDate, tvCondition, tvMaxTemp, tvMinTemp;
        private ImageView ivConditionIcon;

        public ForecastViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLocationName = itemView.findViewById(R.id.tvLocationName);
            tvForecastDate = itemView.findViewById(R.id.tvForecastDate);
            tvCondition = itemView.findViewById(R.id.tvCondition);
            tvMaxTemp = itemView.findViewById(R.id.tvMaxTemp);
            tvMinTemp = itemView.findViewById(R.id.tvMinTemp);
            ivConditionIcon = itemView.findViewById(R.id.ivConditionIcon);
        }

        public void bind(ForecastDay forecastDay, String locationName, int locationId) {
            tvLocationName.setText(locationName + " (ID: " + locationId + ")");
            tvForecastDate.setText("Fecha: " + forecastDay.getDate());
            
            if (forecastDay.getDay() != null) {
                tvMaxTemp.setText(String.format("Max: %.1f°C", forecastDay.getDay().getMaxtempC()));
                tvMinTemp.setText(String.format("Min: %.1f°C", forecastDay.getDay().getMintempC()));
                
                if (forecastDay.getDay().getCondition() != null) {
                    tvCondition.setText(forecastDay.getDay().getCondition().getText());
                    
                    // Cargar icono del clima
                    String iconUrl = "https:" + forecastDay.getDay().getCondition().getIcon();
                    Glide.with(itemView.getContext())
                            .load(iconUrl)
                            .into(ivConditionIcon);
                }
            }
        }
    }
}
