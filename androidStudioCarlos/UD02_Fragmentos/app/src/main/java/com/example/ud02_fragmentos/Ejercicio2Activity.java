package com.example.ud02_fragmentos;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class Ejercicio2Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio2);

        if (savedInstanceState == null) {
            FragmentManager FM = getSupportFragmentManager();
            FragmentTransaction FT = FM.beginTransaction();

            Fragmento1 fragment1 = new Fragmento1();
            Fragmento2 fragment2 = new Fragmento2();

            FT.add(R.id.contenedor_superior, fragment1);
            FT.add(R.id.contenedor_inferior, fragment2);
            FT.commit();
        }
    }
}
