package com.example.lab3_20221957;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnIngresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnIngresar = findViewById(R.id.btnIngresar);

        btnIngresar.setOnClickListener(v -> {
            if (isNetworkAvailable()) {
                // Si hay conexión, ir a AppActivity
                Intent intent = new Intent(MainActivity.this, AppActivity.class);
                startActivity(intent);
            } else {
                // Si no hay conexión, mostrar dialog
                showNoInternetDialog();
            }
        });
    }

    /**
     * Verifica si hay conexión a Internet
     */
    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager = 
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /**
     * Muestra un dialog cuando no hay conexión a Internet
     */
    private void showNoInternetDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Sin Conexión a Internet")
                .setMessage("No se detectó conexión a Internet. Por favor, habilita tu conexión para continuar.")
                .setPositiveButton("Configuración", (dialog, which) -> {
                    // Redirigir a configuración de red
                    Intent intent = new Intent(Settings.ACTION_WIRELESS_SETTINGS);
                    startActivity(intent);
                })
                .setNegativeButton("Cancelar", (dialog, which) -> {
                    dialog.dismiss();
                })
                .setCancelable(false)
                .show();
    }
}