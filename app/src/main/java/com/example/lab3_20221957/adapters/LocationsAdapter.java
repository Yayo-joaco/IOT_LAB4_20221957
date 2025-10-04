package com.example.lab3_20221957.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3_20221957.R;
import com.example.lab3_20221957.models.Location;

import java.util.ArrayList;
import java.util.List;

public class LocationsAdapter extends RecyclerView.Adapter<LocationsAdapter.LocationViewHolder> {

    private List<Location> locations = new ArrayList<>();
    private OnLocationClickListener listener;

    public interface OnLocationClickListener {
        void onLocationClick(Location location);
    }

    public LocationsAdapter(OnLocationClickListener listener) {
        this.listener = listener;
    }

    public void setLocations(List<Location> locations) {
        this.locations = locations;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_location, parent, false);
        return new LocationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        Location location = locations.get(position);
        holder.bind(location);
    }

    @Override
    public int getItemCount() {
        return locations.size();
    }

    class LocationViewHolder extends RecyclerView.ViewHolder {
        private TextView tvLocationName, tvLocationRegion, tvLocationCountry, 
                         tvLocationId, tvLocationLat, tvLocationLon;

        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLocationName = itemView.findViewById(R.id.tvLocationName);
            tvLocationRegion = itemView.findViewById(R.id.tvLocationRegion);
            tvLocationCountry = itemView.findViewById(R.id.tvLocationCountry);
            tvLocationId = itemView.findViewById(R.id.tvLocationId);
            tvLocationLat = itemView.findViewById(R.id.tvLocationLat);
            tvLocationLon = itemView.findViewById(R.id.tvLocationLon);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onLocationClick(locations.get(position));
                }
            });
        }

        public void bind(Location location) {
            tvLocationName.setText(location.getName());
            tvLocationRegion.setText("Región: " + location.getRegion());
            tvLocationCountry.setText("País: " + location.getCountry());
            tvLocationId.setText("ID: " + location.getId());
            tvLocationLat.setText("Lat: " + location.getLat());
            tvLocationLon.setText("Lon: " + location.getLon());
        }
    }
}
