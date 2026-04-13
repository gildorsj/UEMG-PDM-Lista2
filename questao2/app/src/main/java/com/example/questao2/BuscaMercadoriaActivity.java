package com.example.questao2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao2.model.DataStore;
import com.example.questao2.model.Mercadoria;

public class BuscaMercadoriaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_busca_mercadoria);

        EditText edtNomeBusca = findViewById(R.id.edtNomeBusca);
        Button btnBuscar = findViewById(R.id.btnBuscar);
        TextView tvResultado = findViewById(R.id.tvResultado);

        btnBuscar.setOnClickListener(v -> {
            String nome = edtNomeBusca.getText().toString().trim();

            if (nome.isEmpty()) {
                Toast.makeText(this, "Digite um nome para buscar!", Toast.LENGTH_SHORT).show();
                return;
            }

            Mercadoria m = DataStore.getInstance().buscarMercadoriaPorNome(nome);

            if (m != null) {
                String resultado = "=== Mercadoria Encontrada ===\n\n"
                        + "Código: " + m.getCodigo() + "\n"
                        + "Nome: " + m.getNome() + "\n"
                        + "Peso: " + m.getPeso() + " kg";
                tvResultado.setText(resultado);
            } else {
                tvResultado.setText("Mercadoria não encontrada.");
            }
        });
    }
}
