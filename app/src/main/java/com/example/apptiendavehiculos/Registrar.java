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

    EditText marca,modelo,placa,precio,color;
    Button btnGuardar;
    private final String URL = "http://192.168.56.1:3000/vehiculos";

    //canal de comunicacion
    RequestQueue requestQueue;

    private void loadUI() {
       marca= findViewById(R.id.marca);
       modelo=findViewById(R.id.modelo);
       placa=findViewById(R.id.placa);
       precio=findViewById(R.id.precio);
       color=findViewById(R.id.color);
       btnGuardar=findViewById(R.id.btnGuardar);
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
    private void sendDataWS(){
        requestQueue = Volley.newRequestQueue(this);

        //crear n objeto json con los datos requeridos

        JSONObject jsonObject = new JSONObject();
        try{
            jsonObject.put("marca",marca.getText().toString());
            jsonObject.put("modelo",modelo.getText().toString());
            jsonObject.put("color",color.getText().toString());
            jsonObject.put("precio",precio.getText().toString());
            jsonObject.put("placa",placa.getText().toString());

        }catch (Exception error){
            Log.e("Error en JSON",error.toString());
        }

        JsonObjectRequest jsonObjectRequest= new JsonObjectRequest(
                Request.Method.POST,
                URL,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject jsonObject) {
                    try{
                        String id =jsonObject.getString("id");
                        Toast.makeText(getApplicationContext(),id,Toast.LENGTH_SHORT).show();
                    }catch (Exception error){
                        Log.e("Error en JSON",error.toString());
                    }


                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        Log.e("Error en WS:", volleyError.toString());
                    }
                }

        );
        requestQueue.add(jsonObjectRequest);
    }
}