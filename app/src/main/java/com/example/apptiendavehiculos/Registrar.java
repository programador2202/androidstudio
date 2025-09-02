package com.example.apptiendavehiculos;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class Registrar extends AppCompatActivity {

    EditText marca, modelo, placa, precio, color;
    Button btnGuardar;
    private final String URL = "http://192.168.56.1:3000/vehiculos";

    //canal de comunicacion
    RequestQueue requestQueue;

    private void loadUI() {
        marca = findViewById(R.id.marca);
        modelo = findViewById(R.id.modelo);
        placa = findViewById(R.id.placa);
        precio = findViewById(R.id.precio);
        color = findViewById(R.id.color);
        btnGuardar = findViewById(R.id.btnGuardar);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registrar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadUI();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendDataWS();
            }
        });
    }//ONCREATE

    private void sendDataWS() {
        requestQueue = Volley.newRequestQueue(this);

        if (marca.getText().toString().isEmpty() ||
                modelo.getText().toString().isEmpty() ||
                color.getText().toString().isEmpty() ||
                precio.getText().toString().isEmpty() ||
                placa.getText().toString().isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("marca", marca.getText().toString());
            jsonObject.put("modelo", modelo.getText().toString());
            jsonObject.put("color", color.getText().toString());
            jsonObject.put("precio", precio.getText().toString());
            jsonObject.put("placa", placa.getText().toString());
        } catch (Exception error) {
            Log.e("Error en JSON", error.toString());
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                URL,
                jsonObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            String id = response.getString("id");
                            Toast.makeText(getApplicationContext(), "Vehículo registrado con ID: " + id, Toast.LENGTH_SHORT).show();
                        } catch (Exception error) {
                            Log.e("Error en JSON", error.toString());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Error en WS:", error.toString());
                        Toast.makeText(getApplicationContext(), "Error al conectar con el servidor", Toast.LENGTH_LONG).show();
                    }
                }
        );

        requestQueue.add(jsonObjectRequest);
    }
}