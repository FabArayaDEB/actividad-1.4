package com.example.actividad14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnIrAInicio;
    private TextView tvNombreFoto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar vistas
        btnIrAInicio = findViewById(R.id.btnIrAInicio);
        tvNombreFoto = findViewById(R.id.tvNombreFoto);

        // Verificar si se recibió información de la actividad de inicio
        Intent intent = getIntent();
        if (intent.hasExtra("nombreFoto")) {
            String nombreFoto = intent.getStringExtra("nombreFoto");
            tvNombreFoto.setText("Nombre de foto recibido: " + nombreFoto);
            tvNombreFoto.setVisibility(View.VISIBLE);
        }

        // Configurar botón para ir a la actividad de inicio
        btnIrAInicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear Intent para navegar a la actividad de inicio
                Intent intentInicio = new Intent(MainActivity.this, inicio.class);
                startActivity(intentInicio);
                
                Toast.makeText(MainActivity.this, "Navegando a la actividad de inicio", Toast.LENGTH_SHORT).show();
            }
        });
    }
}