package com.example.questao2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao2.model.DataStore;

public class CadastroServicoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_servico);

        EditText edtCodigo = findViewById(R.id.edtCodigo);
        EditText edtNome = findViewById(R.id.edtNome);
        EditText edtValorHora = findViewById(R.id.edtValorHora);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);

        btnCadastrar.setOnClickListener(v -> {
            String codigoStr = edtCodigo.getText().toString().trim();
            String nome = edtNome.getText().toString().trim();
            String valorStr = edtValorHora.getText().toString().trim();

            if (codigoStr.isEmpty() || nome.isEmpty() || valorStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            int codigo = Integer.parseInt(codigoStr);
            double valorHora = Double.parseDouble(valorStr);

            DataStore.getInstance().cadastraServico(codigo, nome, valorHora);
            Toast.makeText(this, "Serviço cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
