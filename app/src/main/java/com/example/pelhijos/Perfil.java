package com.example.pelhijos;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class Perfil extends AppCompatActivity {

    private TextInputLayout tilNombre, tilTelefono, tilCorreo;
    private TextInputEditText etNombre, etTelefono, etCorreo;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        prefs = getSharedPreferences("perfil_usuario", MODE_PRIVATE);

        tilNombre = findViewById(R.id.til_nombre);
        tilTelefono = findViewById(R.id.til_telefono);
        tilCorreo = findViewById(R.id.til_correo);
        etNombre = findViewById(R.id.et_nombre);
        etTelefono = findViewById(R.id.et_telefono);
        etCorreo = findViewById(R.id.et_correo);
        Button btnGuardar = findViewById(R.id.btn_guardar);

        cargarDatos();

        btnGuardar.setOnClickListener(v -> {
            if (validar()) {
                guardarDatos();
            }
        });
    }

    private boolean validar() {
        String nombre = etNombre.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        boolean ok = true;

        if (nombre.length() < 3) {
            tilNombre.setError("Ingresa tu nombre completo");
            ok = false;
        } else {
            tilNombre.setError(null);
        }

        if (telefono.length() != 10) {
            tilTelefono.setError("El teléfono debe tener 10 dígitos");
            ok = false;
        } else {
            tilTelefono.setError(null);
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            tilCorreo.setError("Correo electrónico no válido");
            ok = false;
        } else {
            tilCorreo.setError(null);
        }

        return ok;
    }

    private void guardarDatos() {
        prefs.edit()
                .putString("nombre", etNombre.getText().toString().trim())
                .putString("telefono", etTelefono.getText().toString().trim())
                .putString("correo", etCorreo.getText().toString().trim())
                .putBoolean("registrado", true)
                .apply();

        Toast.makeText(this, "¡Alta realizada con éxito!", Toast.LENGTH_SHORT).show();
        finish(); // regresa a la pantalla anterior
    }

    private void cargarDatos() {
        etNombre.setText(prefs.getString("nombre", ""));
        etTelefono.setText(prefs.getString("telefono", ""));
        etCorreo.setText(prefs.getString("correo", ""));
    }
}