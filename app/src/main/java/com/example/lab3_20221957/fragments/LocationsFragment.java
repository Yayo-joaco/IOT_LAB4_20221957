package com.example.lab3_20221957.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3_20221957.R;
import com.example.lab3_20221957.adapters.LocationsAdapter;
import com.example.lab3_20221957.api.RetrofitClient;
import com.example.lab3_20221957.api.WeatherApiService;
import com.example.lab3_20221957.models.Location;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LocationsFragment extends Fragment implements LocationsAdapter.OnLocationClickListener {

    private EditText etSearchLocation;
    private Button btnSearch;
    private RecyclerView rvLocations;
    private LocationsAdapter adapter;
    private WeatherApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_locations, container, false);

        // Inicializar vistas
        etSearchLocation = view.findViewById(R.id.etSearchLocation);
        btnSearch = view.findViewById(R.id.btnSearch);
        rvLocations = view.findViewById(R.id.rvLocations);

        // Configurar RecyclerView
        rvLocations.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new LocationsAdapter(this);
        rvLocations.setAdapter(adapter);

        // Inicializar API Service
        apiService = RetrofitClient.getApiService();

        // Configurar botón de búsqueda
        btnSearch.setOnClickListener(v -> searchLocations());

        return view;
    }

    private void searchLocations() {
        String query = etSearchLocation.getText().toString().trim();
        
        if (query.isEmpty()) {
            Toast.makeText(getContext(), "Por favor ingrese una ubicación", Toast.LENGTH_SHORT).show();
            return;
        }

        // Hacer llamada a la API
        Call<List<Location>> call = apiService.searchLocations(WeatherApiService.API_KEY, query);
        call.enqueue(new Callback<List<Location>>() {
            @Override
            public void onResponse(Call<List<Location>> call, Response<List<Location>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Location> locations = response.body();
                    if (locations.isEmpty()) {
                        Toast.makeText(getContext(), "No se encontraron ubicaciones", Toast.LENGTH_SHORT).show();
                    } else {
                        adapter.setLocations(locations);
                    }
                } else {
                    Toast.makeText(getContext(), "Error al buscar ubicaciones", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Location>> call, Throwable t) {
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onLocationClick(Location location) {
        // Navegar al fragmento de pronóstico con los datos de la ubicación
        Bundle bundle = new Bundle();
        bundle.putInt("locationId", location.getId());
        bundle.putString("locationName", location.getName());
        
        Navigation.findNavController(requireView())
                .navigate(R.id.action_locations_to_forecast, bundle);
    }
}
