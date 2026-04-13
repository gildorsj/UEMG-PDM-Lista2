package com.example.questao3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao3.model.Midia;
import com.example.questao3.model.MidiaStore;

public class ReproduzirMidiaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reproduzir_midia);

        EditText edtTituloReproduzir = findViewById(R.id.edtTituloReproduzir);
        Button btnReproduzir = findViewById(R.id.btnReproduzir);
        TextView tvResultado = findViewById(R.id.tvResultado);

        btnReproduzir.setOnClickListener(v -> {
            String titulo = edtTituloReproduzir.getText().toString().trim();

            if (titulo.isEmpty()) {
                Toast.makeText(this, "Digite um título!", Toast.LENGTH_SHORT).show();
                return;
            }

            Midia m = MidiaStore.getInstance().buscarPorTitulo(titulo);

            if (m != null) {
                tvResultado.setText(m.reproduzir());
            } else {
                tvResultado.setText("Mídia não encontrada.");
            }
        });
    }
}
