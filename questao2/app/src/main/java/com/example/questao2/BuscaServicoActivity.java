package com.example.questao2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao2.model.DataStore;
import com.example.questao2.model.Servico;

public class BuscaServicoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_busca_servico);

        EditText edtNomeBusca = findViewById(R.id.edtNomeBusca);
        Button btnBuscar = findViewById(R.id.btnBuscar);
        TextView tvResultado = findViewById(R.id.tvResultado);

        btnBuscar.setOnClickListener(v -> {
            String nome = edtNomeBusca.getText().toString().trim();

            if (nome.isEmpty()) {
                Toast.makeText(this, "Digite um nome para buscar!", Toast.LENGTH_SHORT).show();
                return;
            }

            Servico s = DataStore.getInstance().buscarServicoPorNome(nome);

            if (s != null) {
                String resultado = "=== Serviço Encontrado ===\n\n"
                        + "Código: " + s.getCodigo() + "\n"
                        + "Nome: " + s.getNome() + "\n"
                        + "Valor/Hora: R$ " + String.format("%.2f", s.getValorHora());
                tvResultado.setText(resultado);
            } else {
                tvResultado.setText("Serviço não encontrado.");
            }
        });
    }
}
