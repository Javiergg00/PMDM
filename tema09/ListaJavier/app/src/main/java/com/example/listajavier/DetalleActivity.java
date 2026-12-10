package com.example.listajavier;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";
    private static final String URL_VER = "http://10.0.2.2/api/ver.php";

    private ImageView ivDetalle;
    private TextView tvTituloDetalle;
    private TextView tvPlataformaDetalle;
    private TextView tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar barra = findViewById(R.id.barra);
        setSupportActionBar(barra);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ivDetalle = findViewById(R.id.ivDetalle);
        tvTituloDetalle = findViewById(R.id.tvTituloDetalle);
        tvPlataformaDetalle = findViewById(R.id.tvPlataformaDetalle);
        tvMensaje = findViewById(R.id.tvMensaje);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);

        String url = Uri.parse(URL_VER).buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        RequestQueue cola = Volley.newRequestQueue(this);
        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> mostrarVideojuego(respuesta),
                error -> mostrarError(error));
        cola.add(peticion);
    }

    private void mostrarVideojuego(JSONObject objeto) {
        try {
            String titulo = objeto.getString("titulo");
            tvTituloDetalle.setText(titulo);
            tvPlataformaDetalle.setText(objeto.getString("plataforma"));
            Glide.with(this)
                    .load(objeto.getString("imagen"))
                    .into(ivDetalle);
            getSupportActionBar().setTitle(titulo);
        } catch (JSONException e) {
            Log.e("DetalleActivity", "El JSON de la respuesta no es válido", e);
            Toast.makeText(this, "No se pudo leer la respuesta del servidor", Toast.LENGTH_LONG).show();
        }
    }

    private void mostrarError(VolleyError error) {
        Log.e("DetalleActivity", "No se pudo pedir el videojuego", error);
        ivDetalle.setVisibility(View.GONE);
        tvMensaje.setVisibility(View.VISIBLE);
        if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
            tvMensaje.setText("Este videojuego ya no está en el servidor");
        } else {
            tvMensaje.setText("No se ha podido conectar con el servidor");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}