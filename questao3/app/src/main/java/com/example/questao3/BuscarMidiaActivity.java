package com.example.questao3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao3.model.Midia;
import com.example.questao3.model.MidiaStore;

public class BuscarMidiaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_midia);

        EditText edtTituloBusca = findViewById(R.id.edtTituloBusca);
        Button btnBuscar = findViewById(R.id.btnBuscar);
        TextView tvResultado = findViewById(R.id.tvResultado);

        btnBuscar.setOnClickListener(v -> {
            String titulo = edtTituloBusca.getText().toString().trim();

            if (titulo.isEmpty()) {
                Toast.makeText(this, "Digite um título para buscar!", Toast.LENGTH_SHORT).show();
                return;
            }

            Midia m = MidiaStore.getInstance().buscarPorTitulo(titulo);

            if (m != null) {
                tvResultado.setText(m.exibirDetalhes());
            } else {
                tvResultado.setText("Mídia não encontrada.");
            }
        });
    }
}
