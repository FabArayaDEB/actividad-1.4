package com.example.actividad14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class inicio extends AppCompatActivity {

    private EditText ETNombreFoto;
    private Button BTAceptar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar vistas
        ETNombreFoto = findViewById(R.id.ETNombreFoto);
        BTAceptar = findViewById(R.id.BTAceptar);

        // Configurar el botón Aceptar
        BTAceptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombreFoto = ETNombreFoto.getText().toString().trim();
                
                if (!nombreFoto.isEmpty()) {
                    // Crear Intent para enviar el nombre a MainActivity
                    Intent intent = new Intent(inicio.this, MainActivity.class);
                    intent.putExtra("nombreFoto", nombreFoto);
                    
                    Toast.makeText(inicio.this, "Nombre enviado: " + nombreFoto, Toast.LENGTH_SHORT).show();
                    startActivity(intent);
                } else {
                    Toast.makeText(inicio.this, "Por favor ingresa un nombre para la foto", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}