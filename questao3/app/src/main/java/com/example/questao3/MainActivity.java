package com.example.questao3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnCadastrar = findViewById(R.id.btnCadastrar);
        Button btnListar = findViewById(R.id.btnListar);
        Button btnBuscar = findViewById(R.id.btnBuscar);
        Button btnReproduzir = findViewById(R.id.btnReproduzir);
        Button btnSair = findViewById(R.id.btnSair);

        btnCadastrar.setOnClickListener(v ->
            startActivity(new Intent(this, CadastroMidiaActivity.class))
        );

        btnListar.setOnClickListener(v ->
            startActivity(new Intent(this, ListarMidiasActivity.class))
        );

        btnBuscar.setOnClickListener(v ->
            startActivity(new Intent(this, BuscarMidiaActivity.class))
        );

        btnReproduzir.setOnClickListener(v ->
            startActivity(new Intent(this, ReproduzirMidiaActivity.class))
        );

        btnSair.setOnClickListener(v -> finishAffinity());
    }
}
