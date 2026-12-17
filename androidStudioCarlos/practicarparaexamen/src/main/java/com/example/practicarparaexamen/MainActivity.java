package com.example.practicarparaexamen;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import android.Manifest;
import android.content.pm.PackageManager;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    private Button btnMostrarDialogo;
    private TextView tvMensaje;
    private int contador = 0;

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_limpiar) {
            tvMensaje.setText("");
            Toast.makeText(this, "Mensaje borrado", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_mayusculas) {
            String textoActual = tvMensaje.getText().toString();
            tvMensaje.setText(textoActual.toUpperCase());
            Toast.makeText(this, "Convertido a mayúsculas", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // ==========================================
    // 3. MÉTODO ONCREATE
    // ==========================================
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }

        btnMostrarDialogo = findViewById(R.id.btnMostrarDialogo);
        btnMostrarDialogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarDialogo();
            }
        });

        // ==========================================
        // EJERCICIO 1. SALUDO + POPUP MENU
        // ==========================================
        EditText etNombre = findViewById(R.id.etNombre);
        Button btnSaludar = findViewById(R.id.btnSaludar);
        tvMensaje = findViewById(R.id.tvMensaje);

        // Registrar pulsación larga en tvMensaje para el Context Menu
        registerForContextMenu(tvMensaje);

        btnSaludar.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                String nombre = etNombre.getText().toString();

                if (nombre.isEmpty()) {
                    NotificationManager notificacionNombreVacio = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
                    String canalID = "canalBasico";
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        NotificationChannel canalNotificacion = new NotificationChannel(canalID, "Nombre Vacío", NotificationManager.IMPORTANCE_DEFAULT);
                        notificacionNombreVacio.createNotificationChannel(canalNotificacion);
                    }
                    NotificationCompat.Builder constructorNotificacion = new NotificationCompat.Builder(MainActivity.this, canalID)
                            .setSmallIcon(android.R.drawable.ic_dialog_info)
                            .setContentTitle("Campo nombre vacío")
                            .setContentText("El campo nombre esta vacío")
                            .setPriority(NotificationCompat.PRIORITY_DEFAULT);

                    notificacionNombreVacio.notify(1, constructorNotificacion.build());
                } else {
                    tvMensaje.setTextSize(20);
                    tvMensaje.setText("Hola " + nombre + " !");
                    Toast.makeText(MainActivity.this, "Saludo correcto", Toast.LENGTH_SHORT).show();
                }

            }
        });
        // ==========================================
        // EJERCICIO 1. FIN SALUDO + POPUP MENU
        // ==========================================

        // ==========================================
        // EJERCICIO 2. BORRAR CON ALERTDIALOG
        // ==========================================
        Button btnBorrar = findViewById(R.id.btnBorrar);

        btnBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

                builder.setTitle("Confirmación");
                builder.setMessage("¿Seguro que quieres borrar el nombre?");

                builder.setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        etNombre.setText("");
                        Toast.makeText(MainActivity.this, "Borrado", Toast.LENGTH_SHORT).show();
                    }
                });

                builder.setNegativeButton("No", null);
                builder.create().show();
            }
        });
        // ==========================================
        // EJERCICIO 2. FIN DE BORRAR CON ALERTDIALOG
        // ==========================================

        // ==========================================
        // EJERCICIO 3. SELECTOR DE FECHA
        // ==========================================
        Button btnFecha = findViewById(R.id.btnFecha);
        TextView tvFecha = findViewById(R.id.tvFecha);

        btnFecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendario = Calendar.getInstance();

                int añoActual = calendario.get(Calendar.YEAR);
                int mesActual = calendario.get(Calendar.MONTH);
                int diaActual = calendario.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePicker = new DatePickerDialog(MainActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        int mesReal = month + 1;
                        tvFecha.setText("Fecha seleccionada: " + dayOfMonth + "/" + mesReal + "/" + year);
                    }
                }, añoActual, mesActual, diaActual);

                datePicker.show();
            }
        });
        // ==========================================
        // EJERCICIO 3. FIN DE SELECTOR DE FECHA
        // ==========================================

        // ==========================================
        // EJERCICIO 4. SELECTOR DE HORA
        // ==========================================
        Button btnHora = findViewById(R.id.btnHora);
        TextView tvHora = findViewById(R.id.tvHora);

        btnHora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendario = Calendar.getInstance();

                int horaActual = calendario.get(Calendar.HOUR_OF_DAY);
                int minutoActual = calendario.get(Calendar.MINUTE);

                TimePickerDialog timerPicker = new TimePickerDialog(
                        MainActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @SuppressLint({"DefaultLocale", "SetTextI18n"})
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        tvHora.setText("Hora seleccionada: " + hourOfDay + ":" + String.format("%02d", minute));
                    }
                }, horaActual, minutoActual, true);

                timerPicker.show();
            }
        });
        // ==========================================
        // EJERCICIO 4. FIN DE SELECTOR DE HORA
        // ==========================================

        // ==========================================
        // EJERCICIO 5. APERTURA DE PÁGINA WEB
        // ==========================================
        Button btnNotificacion = findViewById(R.id.btnNotificacion);

        btnNotificacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NotificationManager notificator = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

                String canalID = "canal_IES";

                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    NotificationChannel canalDeNotificacion = new NotificationChannel(canalID, "Notificación IES Joan Coromines", NotificationManager.IMPORTANCE_DEFAULT);
                    notificator.createNotificationChannel(canalDeNotificacion);
                }
                Intent abrirPaginaGVA = new Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://portal.edu.gva.es/iesjoancoromines/es/centro/"));

                startActivity(abrirPaginaGVA);
            }
        });
        // ==========================================
        // EJERCICIO 5. FIN DE LA APERTURA DE PÁGINA WEB
        // ==========================================

        // ==========================================
        // EJERCICIO 6. CONTADOR DE CLICKS
        // ==========================================
        Button btnContador = findViewById(R.id.btnContador);
        TextView tvContador = findViewById(R.id.tvContador);
        btnContador.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                contador++;
                tvContador.setText("Contador de clicks: " + contador);
            }
        });
        // ==========================================
        // EJERCICIO 6. FIN DE CONTADOR DE CLICKS
        // ==========================================
    }

    private void mostrarDialogo() {
        AlertDialog.Builder alertDialogBuilder = createAlertDialogBuilder();

        alertDialogBuilder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(MainActivity.this, "Has pulsado Cancelar", Toast.LENGTH_SHORT).show();
            }
        });

        alertDialogBuilder.setNeutralButton("Más tarde", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(MainActivity.this, "Has pulsado mas tarde", Toast.LENGTH_SHORT).show();
            }
        });

        alertDialogBuilder.show();
    }

    private AlertDialog.Builder createAlertDialogBuilder() {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(this);
        alertDialogBuilder.setTitle("Confirmación?");
        alertDialogBuilder.setMessage("Que acción quieres hacer?");

        alertDialogBuilder.setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(MainActivity.this, "Has pulsado Aceptar", Toast.LENGTH_SHORT).show();
            }
        });
        return alertDialogBuilder;
    }
}
