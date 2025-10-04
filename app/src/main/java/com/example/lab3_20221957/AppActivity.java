package com.example.lab3_20221957;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

public class AppActivity extends AppCompatActivity {

    private NavController navController;
    private Button btnLocations, btnPronostico, btnFuturo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app);

        // Configurar Navigation Component
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
        }

        // Configurar botones de navegación
        btnLocations = findViewById(R.id.btnLocations);
        btnPronostico = findViewById(R.id.btnPronostico);
        btnFuturo = findViewById(R.id.btnFuturo);

        btnLocations.setOnClickListener(v -> {
            // Limpiar el back stack y navegar a Locations
            navController.popBackStack(R.id.locationsFragment, false);
            navController.navigate(R.id.locationsFragment);
        });

        btnPronostico.setOnClickListener(v -> {
            // Limpiar el back stack y navegar a Forecast
            navController.popBackStack(R.id.locationsFragment, false);
            navController.navigate(R.id.forecastFragment);
        });

        btnFuturo.setOnClickListener(v -> {
            // Limpiar el back stack y navegar a Future
            navController.popBackStack(R.id.locationsFragment, false);
            navController.navigate(R.id.futureFragment);
        });

        // Manejar botón atrás con API moderna
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Si estamos en el fragmento inicial, salir de la actividad
                if (navController.getCurrentDestination() != null 
                        && navController.getCurrentDestination().getId() == R.id.locationsFragment) {
                    finish();
                } else {
                    // De lo contrario, navegar hacia atrás
                    if (!navController.navigateUp()) {
                        finish();
                    }
                }
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
}
