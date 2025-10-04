package com.example.lab3_20221957.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3_20221957.R;
import com.example.lab3_20221957.adapters.ForecastAdapter;
import com.example.lab3_20221957.api.RetrofitClient;
import com.example.lab3_20221957.api.WeatherApiService;
import com.example.lab3_20221957.models.ForecastResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ForecastFragment extends Fragment implements SensorEventListener {

    private EditText etIdLocation, etDaysForecast;
    private Button btnSearchForecast;
    private RecyclerView rvForecast;
    private ForecastAdapter adapter;
    private WeatherApiService apiService;

    private int locationId = -1;
    private String locationName = "";

    // Sensor de Acelerómetro
    private SensorManager sensorManager;
    private Sensor accelerometer;
    
    // Variables para detección de shake
    private static final float SHAKE_THRESHOLD = 10.0f; // Umbral en m/s²
    private static final int SHAKE_TIME_LAPSE = 500; // Tiempo entre shakes en ms
    private long lastShakeTime = 0;
    
    // Variables para guardar última aceleración
    private float lastX, lastY, lastZ;
    private boolean isFirstUpdate = true;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_forecast, container, false);

        // Inicializar vistas
        etIdLocation = view.findViewById(R.id.etIdLocation);
        etDaysForecast = view.findViewById(R.id.etDaysForecast);
        btnSearchForecast = view.findViewById(R.id.btnSearchForecast);
        rvForecast = view.findViewById(R.id.rvForecast);

        // Configurar RecyclerView
        rvForecast.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ForecastAdapter();
        rvForecast.setAdapter(adapter);

        // Inicializar API Service
        apiService = RetrofitClient.getApiService();

        // Inicializar Sensor Manager y Acelerómetro
        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }

        // Obtener argumentos si vienen desde LocationsFragment
        if (getArguments() != null) {
            locationId = getArguments().getInt("locationId", -1);
            locationName = getArguments().getString("locationName", "");
            
            if (locationId != -1) {
                // Si viene desde Locations, buscar automáticamente con 14 días
                etIdLocation.setText(String.valueOf(locationId));
                etDaysForecast.setText("14");
                searchForecast();
            }
        }

        // Configurar botón de búsqueda
        btnSearchForecast.setOnClickListener(v -> searchForecast());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Registrar el listener del acelerómetro cuando el fragmento está visible
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
            Toast.makeText(getContext(), "Acelerómetro activado - Agita para deshacer", 
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // Desregistrar el listener cuando el fragmento no está visible
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    private void searchForecast() {
        String idLocationStr = etIdLocation.getText().toString().trim();
        String daysForecastStr = etDaysForecast.getText().toString().trim();

        if (idLocationStr.isEmpty() || daysForecastStr.isEmpty()) {
            Toast.makeText(getContext(), "Por favor complete todos los campos", 
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int days;
        try {
            days = Integer.parseInt(daysForecastStr);
            if (days < 1 || days > 14) {
                Toast.makeText(getContext(), "Los días deben estar entre 1 y 14", 
                        Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Días inválidos", Toast.LENGTH_SHORT).show();
            return;
        }

        String query = "id:" + idLocationStr;

        // Hacer llamada a la API
        Call<ForecastResponse> call = apiService.getForecast(WeatherApiService.API_KEY, query, days);
        call.enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ForecastResponse forecastResponse = response.body();
                    
                    if (forecastResponse.getForecast() != null && 
                            forecastResponse.getForecast().getForecastday() != null) {
                        
                        String locName = locationName.isEmpty() ? 
                                forecastResponse.getLocation().getName() : locationName;
                        int locId = locationId == -1 ? 
                                Integer.parseInt(idLocationStr) : locationId;
                        
                        adapter.setForecastDays(
                                forecastResponse.getForecast().getForecastday(), 
                                locName, 
                                locId
                        );
                    } else {
                        Toast.makeText(getContext(), "No hay datos de pronóstico", 
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getContext(), "Error al obtener pronóstico", 
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ========== MÉTODOS DEL SENSOR (SensorEventListener) ==========

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            if (isFirstUpdate) {
                lastX = x;
                lastY = y;
                lastZ = z;
                isFirstUpdate = false;
                return;
            }

            // Calcular la diferencia de aceleración en cada eje
            float deltaX = Math.abs(lastX - x);
            float deltaY = Math.abs(lastY - y);
            float deltaZ = Math.abs(lastZ - z);

            // Calcular la aceleración total
            float acceleration = (deltaX + deltaY + deltaZ);

            // Actualizar últimos valores
            lastX = x;
            lastY = y;
            lastZ = z;

            // Verificar si supera el umbral y ha pasado suficiente tiempo
            long currentTime = System.currentTimeMillis();
            if (acceleration > SHAKE_THRESHOLD) {
                if (currentTime - lastShakeTime > SHAKE_TIME_LAPSE) {
                    lastShakeTime = currentTime;
                    onShakeDetected();
                }
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // No necesitamos implementar nada aquí
    }

    /**
     * Método llamado cuando se detecta una agitación del dispositivo
     */
    private void onShakeDetected() {
        // Verificar que hay datos para eliminar
        if (adapter.getItemCount() == 0) {
            Toast.makeText(getContext(), "No hay pronósticos para eliminar", 
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Mostrar Dialog de confirmación
        new AlertDialog.Builder(requireContext())
                .setTitle("Deshacer Acción")
                .setMessage("¿Desea eliminar los pronósticos mostrados?\n\n" +
                        "Aceleración detectada: Agitación del dispositivo")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Sí, Eliminar", (dialog, which) -> {
                    // Limpiar los pronósticos
                    clearForecasts();
                    Toast.makeText(getContext(), "Pronósticos eliminados", 
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", (dialog, which) -> {
                    dialog.dismiss();
                })
                .setCancelable(true)
                .show();
    }

    /**
     * Limpia los pronósticos del RecyclerView
     */
    private void clearForecasts() {
        // Limpiar los datos del adapter
        adapter.setForecastDays(new java.util.ArrayList<>(), "", -1);
        
        // Limpiar los campos de texto
        etIdLocation.setText("");
        etDaysForecast.setText("");
        
        // Resetear variables
        locationId = -1;
        locationName = "";
    }
}
