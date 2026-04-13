package com.example.exercicio_aula03;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CicloDeVida_Main";

    private EditText edtNome, edtIdade;

    // ============================
    // EXERCÍCIO 2 - Ciclo de Vida
    // ============================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate chamado");

        edtNome = findViewById(R.id.edtNome);
        edtIdade = findViewById(R.id.edtIdade);
        Button btnEnviar = findViewById(R.id.btnEnviar);

        // ============================
        // EXERCÍCIO 1 - Envio de dados
        // ============================
        btnEnviar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String idadeStr = edtIdade.getText().toString().trim();

            if (nome.isEmpty() || idadeStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            int idade = Integer.parseInt(idadeStr);

            // Cria o Intent e passa os dados com putExtra
            Intent segundaTela = new Intent(this, Tela_dois.class);
            segundaTela.putExtra("nome", nome);
            segundaTela.putExtra("idade", idade);
            startActivity(segundaTela);
        });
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
