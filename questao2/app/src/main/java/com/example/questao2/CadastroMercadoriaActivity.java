package com.example.questao2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao2.model.DataStore;

public class CadastroMercadoriaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_mercadoria);

        EditText edtCodigo = findViewById(R.id.edtCodigo);
        EditText edtNome = findViewById(R.id.edtNome);
        EditText edtPeso = findViewById(R.id.edtPeso);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);

        btnCadastrar.setOnClickListener(v -> {
            String codigoStr = edtCodigo.getText().toString().trim();
            String nome = edtNome.getText().toString().trim();
            String pesoStr = edtPeso.getText().toString().trim();

            if (codigoStr.isEmpty() || nome.isEmpty() || pesoStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            int codigo = Integer.parseInt(codigoStr);
            double peso = Double.parseDouble(pesoStr);

            DataStore.getInstance().cadastraMercadoria(codigo, nome, peso);
            Toast.makeText(this, "Mercadoria cadastrada com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
