package com.example.actividad14;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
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

        // Configurar CalendarView
        CalendarView calendarView = findViewById(R.id.calendarView);
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                Toast.makeText(getApplicationContext(), "Fecha seleccionada: " + selectedDate,
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Configurar SeekBar normal
        SeekBar seekBar = findViewById(R.id.seekBar);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Manejar cambio de progreso
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Cuando inicia el toque
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(MainActivity.this, "Progreso SeekBar: " + seekBar.getProgress(),
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Configurar SeekBar discreto
        SeekBar discreteSeekBar = findViewById(R.id.discreteSeekBar);
        discreteSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Manejar cambio de progreso
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Cuando inicia el toque
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(MainActivity.this, "Progreso SeekBar Discreto: " + seekBar.getProgress(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}