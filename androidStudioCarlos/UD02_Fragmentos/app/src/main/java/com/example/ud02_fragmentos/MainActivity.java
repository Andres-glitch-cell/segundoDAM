package com.example.ud02_fragmentos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainMenuActivity), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnEjercicio1 = findViewById(R.id.btnEjercicio1);
        Button btnEjercicio2 = findViewById(R.id.btnEjercicio2);
        Button btnEjercicio3 = findViewById(R.id.btnEjercicio3);

        btnEjercicio1.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio1Activity.class))
        );

        btnEjercicio2.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio2Activity.class))
        );

        btnEjercicio3.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio3Activity.class))
        );
    }
}
