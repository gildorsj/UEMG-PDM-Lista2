package com.example.exercicio_aula03;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Tela_dois extends AppCompatActivity {

    private static final String TAG = "CicloDeVida_Tela2";

    // ============================
    // EXERCÍCIO 2 - Ciclo de Vida
    // ============================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_dois);
        Log.d(TAG, "onCreate chamado");

        TextView tvNome = findViewById(R.id.tvNome);
        TextView tvIdade = findViewById(R.id.tvIdade);
        Button btnVoltar = findViewById(R.id.btnVoltar);

        // ====================================
        // EXERCÍCIO 1 - Recupera dados do Intent
        // ====================================
        Intent intent = getIntent();
        String nome = intent.getStringExtra("nome");
        int idade = intent.getIntExtra("idade", 0);

        tvNome.setText("Nome: " + nome);
        tvIdade.setText("Idade: " + idade + " anos");

        // Botão voltar finaliza a Activity e retorna à MainActivity
        btnVoltar.setOnClickListener(v -> finish());
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart chamado");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume chamado");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause chamado");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop chamado");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart chamado");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy chamado");
    }
}
