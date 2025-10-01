package com.example.actividad14;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class inicio extends AppCompatActivity {

    private EditText ETNombreFoto;
    private Button BTAceptar;

    private Button btnIniciarHilo;
    private ImageView ivNombreFoto;
    private TextView tvEstado;
    private ExecutorService executor;
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);

                // Inicializar views
        btnIniciarHilo = findViewById(R.id.btnIniciarHilo);
        ivNombreFoto = findViewById(R.id.ivNombreFoto);
        tvEstado = findViewById(R.id.tvEstado);
        
        // Inicializar ExecutorService y Handler
        executor = Executors.newFixedThreadPool(2);
        mainHandler = new Handler(Looper.getMainLooper());
        
        btnIniciarHilo.setOnClickListener(this::onClick);
        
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
    public void onClick(View v) {
        // Preparar UI para carga
        tvEstado.setText("Cargando imagen...");
        btnIniciarHilo.setEnabled(false);
        
        // Cargar imagen en hilo separado
        executor.execute(() -> {
            Bitmap imagen = cargarImagen();
            
            // Actualizar UI en hilo principal
            mainHandler.post(() -> {
                if (imagen != null) {
                    ivNombreFoto.setImageBitmap(imagen);
                    tvEstado.setText("¡Imagen cargada!");
                } else {
                    tvEstado.setText("Error al cargar imagen");
                }
                btnIniciarHilo.setEnabled(true);
            });
        });
    }
    
    private Bitmap cargarImagen() {
        try {
            URL url = new URL("https://picsum.photos/400/300");
            InputStream input = url.openStream();
            return BitmapFactory.decodeStream(input);
        } catch (Exception e) {
            return null;
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null) {
            executor.shutdown();
        }
    }
}
