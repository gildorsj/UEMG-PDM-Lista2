package com.example.questao2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnCadMerc = findViewById(R.id.btnCadastrarMercadoria);
        Button btnCadServ = findViewById(R.id.btnCadastrarServico);
        Button btnBuscaMerc = findViewById(R.id.btnBuscarMercadoria);
        Button btnBuscaServ = findViewById(R.id.btnBuscarServico);
        Button btnSair = findViewById(R.id.btnSair);

        btnCadMerc.setOnClickListener(v ->
            startActivity(new Intent(this, CadastroMercadoriaActivity.class))
        );

        btnCadServ.setOnClickListener(v ->
            startActivity(new Intent(this, CadastroServicoActivity.class))
        );

        btnBuscaMerc.setOnClickListener(v ->
            startActivity(new Intent(this, BuscaMercadoriaActivity.class))
        );

        btnBuscaServ.setOnClickListener(v ->
            startActivity(new Intent(this, BuscaServicoActivity.class))
        );

        btnSair.setOnClickListener(v -> finishAffinity());
    }
}
