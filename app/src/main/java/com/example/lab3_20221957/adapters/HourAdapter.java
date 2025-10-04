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
import com.example.lab3_20221957.models.Hour;

import java.util.ArrayList;
import java.util.List;

public class HourAdapter extends RecyclerView.Adapter<HourAdapter.HourViewHolder> {

    private List<Hour> hours = new ArrayList<>();

    public void setHours(List<Hour> hours) {
        this.hours = hours;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HourViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hour, parent, false);
        return new HourViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HourViewHolder holder, int position) {
        Hour hour = hours.get(position);
        holder.bind(hour);
    }

    @Override
    public int getItemCount() {
        return hours.size();
    }

    static class HourViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTime, tvCondition, tvTemp, tvHumidity, tvRainChance;
        private ImageView ivConditionIcon;

        public HourViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvCondition = itemView.findViewById(R.id.tvCondition);
            tvTemp = itemView.findViewById(R.id.tvTemp);
            tvHumidity = itemView.findViewById(R.id.tvHumidity);
            tvRainChance = itemView.findViewById(R.id.tvRainChance);
            ivConditionIcon = itemView.findViewById(R.id.ivConditionIcon);
        }

        public void bind(Hour hour) {
            tvTime.setText(hour.getTime());
            tvTemp.setText(String.format("%.1f°C", hour.getTempC()));
            tvHumidity.setText(String.format("Humedad: %d%%", hour.getHumidity()));
            tvRainChance.setText(String.format("Lluvia: %d%%", hour.getChanceOfRain()));
            
            if (hour.getCondition() != null) {
                tvCondition.setText(hour.getCondition().getText());
                
                // Cargar icono del clima
                String iconUrl = "https:" + hour.getCondition().getIcon();
                Glide.with(itemView.getContext())
                        .load(iconUrl)
                        .into(ivConditionIcon);
            }
        }
    }
}
