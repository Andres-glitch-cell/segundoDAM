package com.example.ud02_fragmentos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class Ejercicio3Activity extends AppCompatActivity {

    boolean mostrandoFragmento1 = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio3);

        if (savedInstanceState == null) {
            // Al iniciar se muestra el fragmento 1
            FragmentManager FM = getSupportFragmentManager();
            FragmentTransaction FT = FM.beginTransaction();
            FT.add(R.id.contenedor, new Fragmento1());
            FT.commit();
        } else {
            mostrandoFragmento1 = savedInstanceState.getBoolean("MOSTRANDO_FRAGMENTO_1", true);
        }

        Button btnCambiar = findViewById(R.id.btnCambiar);
        btnCambiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager FM = getSupportFragmentManager();
                FragmentTransaction FT = FM.beginTransaction();

                if (mostrandoFragmento1) {
                    FT.replace(R.id.contenedor, new Fragmento2());
                    mostrandoFragmento1 = false;
                } else {
                    FT.replace(R.id.contenedor, new Fragmento1());
                    mostrandoFragmento1 = true;
                }
                FT.commit();
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("MOSTRANDO_FRAGMENTO_1", mostrandoFragmento1);
    }
}
