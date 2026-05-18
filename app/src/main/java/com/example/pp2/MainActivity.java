package com.example.pp2;

import android.graphics.Color; // Para cambiar el color del texto
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast; // Para el mensaje flotante

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etCodigo, etTitulo, etAutor, etPrecio;
    private Button btnMostrar, btnLimpiar;
    private TextView tvResultado;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etCodigo = findViewById(R.id.etCodigo);
        etTitulo = findViewById(R.id.etTitulo);
        etAutor = findViewById(R.id.etAutor);
        etPrecio = findViewById(R.id.etPrecio);
        btnMostrar = findViewById(R.id.btnMostrar);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        tvResultado = findViewById(R.id.tvResultado);

        registerForContextMenu(tvResultado);

        btnMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarInformacion();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarFormulario();
            }
        });
    }

    private void mostrarInformacion() {
        String codigo = etCodigo.getText().toString().trim();
        String titulo = etTitulo.getText().toString().trim();
        String autor = etAutor.getText().toString().trim();
        String precio = etPrecio.getText().toString().trim();

        String resultado = "Código: " + codigo + "\n" +
                "Título: " + titulo + "\n" +
                "Autor: " + autor + "\n" +
                "Precio: $" + precio;

        tvResultado.setTextColor(Color.parseColor("#333333"));
        tvResultado.setText(resultado);
    }

    private void limpiarFormulario() {
        etCodigo.setText("");
        etTitulo.setText("");
        etAutor.setText("");
        etPrecio.setText("");
        tvResultado.setText("");
        tvResultado.setTextColor(Color.parseColor("#333333"));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.item_nuevo) {
            limpiarFormulario();
            return true;
        }
        else if (id == R.id.item_info) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_info)
                    .setMessage(R.string.student_info)
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        }
        else if (id == R.id.item_salir) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_contextual, menu);
        menu.setHeaderTitle(R.string.app_name);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.ctx_cambiar_color) {
            java.util.Random random = new java.util.Random();

            int rojo = random.nextInt(256);
            int verde = random.nextInt(256);
            int azul = random.nextInt(256);

            tvResultado.setTextColor(Color.rgb(rojo, verde, azul));

            return true;
        }
        else if (id == R.id.ctx_limpiar_texto) {
            tvResultado.setText("");
            return true;
        }
        else if (id == R.id.ctx_mostrar_mensaje) {
            Toast.makeText(this, getString(R.string.ctx_mensaje), Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}