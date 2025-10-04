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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab3_20221957.R;
import com.example.lab3_20221957.adapters.HourAdapter;
import com.example.lab3_20221957.api.RetrofitClient;
import com.example.lab3_20221957.api.WeatherApiService;
import com.example.lab3_20221957.models.ForecastResponse;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FutureFragment extends Fragment {

    private EditText etIdLocation, etDateInterest;
    private Button btnSearchDate;
    private RecyclerView rvFutureHours;
    private HourAdapter adapter;
    private WeatherApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_future, container, false);

        // Inicializar vistas
        etIdLocation = view.findViewById(R.id.etIdLocation);
        etDateInterest = view.findViewById(R.id.etDateInterest);
        btnSearchDate = view.findViewById(R.id.btnSearchDate);
        rvFutureHours = view.findViewById(R.id.rvFutureHours);

        // Configurar RecyclerView
        rvFutureHours.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HourAdapter();
        rvFutureHours.setAdapter(adapter);

        // Inicializar API Service
        apiService = RetrofitClient.getApiService();

        // Configurar botón de búsqueda
        btnSearchDate.setOnClickListener(v -> searchByDate());

        return view;
    }

    private void searchByDate() {
        String idLocation = etIdLocation.getText().toString().trim();
        String dateStr = etDateInterest.getText().toString().trim();

        if (idLocation.isEmpty() || dateStr.isEmpty()) {
            Toast.makeText(getContext(), "Por favor complete todos los campos", 
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar formato de fecha (YYYY-MM-DD)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        sdf.setLenient(false);
        
        Date inputDate;
        try {
            inputDate = sdf.parse(dateStr);
        } catch (ParseException e) {
            Toast.makeText(getContext(), "Formato de fecha inválido. Use YYYY-MM-DD", 
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (inputDate == null) {
            Toast.makeText(getContext(), "Fecha inválida", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calcular días de diferencia con hoy
        Calendar today = Calendar.getInstance();
        today.set(Calendar.HOUR_OF_DAY, 0);
        today.set(Calendar.MINUTE, 0);
        today.set(Calendar.SECOND, 0);
        today.set(Calendar.MILLISECOND, 0);

        Calendar inputCal = Calendar.getInstance();
        inputCal.setTime(inputDate);
        inputCal.set(Calendar.HOUR_OF_DAY, 0);
        inputCal.set(Calendar.MINUTE, 0);
        inputCal.set(Calendar.SECOND, 0);
        inputCal.set(Calendar.MILLISECOND, 0);

        long diffMillis = inputCal.getTimeInMillis() - today.getTimeInMillis();
        long diffDays = diffMillis / (1000 * 60 * 60 * 24);

        String query = idLocation.startsWith("id:") ? idLocation : "id:" + idLocation;

        // Decidir qué API usar según la fecha
        if (diffDays >= 14 && diffDays <= 300) {
            // Usar API de Future
            fetchFutureForecast(query, dateStr);
        } else if (diffDays >= -365 && diffDays < 0) {
            // Usar API de History
            fetchHistoryForecast(query, dateStr);
        } else if (diffDays >= 0 && diffDays < 14) {
            Toast.makeText(getContext(), 
                    "Para fechas entre hoy y 14 días, use el fragmento de Pronóstico", 
                    Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(getContext(), 
                    "La fecha debe estar entre 1 año atrás y 300 días adelante", 
                    Toast.LENGTH_LONG).show();
        }
    }

    private void fetchFutureForecast(String query, String date) {
        Call<ForecastResponse> call = apiService.getFutureForecast(
                WeatherApiService.API_KEY, query, date);
        
        call.enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                handleForecastResponse(response);
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchHistoryForecast(String query, String date) {
        Call<ForecastResponse> call = apiService.getHistoryForecast(
                WeatherApiService.API_KEY, query, date);
        
        call.enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                handleForecastResponse(response);
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleForecastResponse(Response<ForecastResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            ForecastResponse forecastResponse = response.body();
            
            if (forecastResponse.getForecast() != null && 
                    forecastResponse.getForecast().getForecastday() != null &&
                    !forecastResponse.getForecast().getForecastday().isEmpty()) {
                
                // Obtener las horas del primer (y único) día
                adapter.setHours(forecastResponse.getForecast().getForecastday().get(0).getHour());
            } else {
                Toast.makeText(getContext(), "No hay datos de pronóstico para esta fecha", 
                        Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getContext(), "Error al obtener pronóstico: " + response.code(), 
                    Toast.LENGTH_SHORT).show();
        }
    }
}
