package com.example.questao3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao3.model.Midia;
import com.example.questao3.model.MidiaStore;
import java.util.ArrayList;

public class ListarMidiasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar_midias);

        TextView tvListagem = findViewById(R.id.tvListagem);
        ArrayList<Midia> midias = MidiaStore.getInstance().getMidias();

        if (midias.isEmpty()) {
            tvListagem.setText("Nenhuma mídia cadastrada.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < midias.size(); i++) {
                sb.append(midias.get(i).exibirDetalhes());
                if (i < midias.size() - 1) {
                    sb.append("\n\n──────────────────\n\n");
                }
            }
            tvListagem.setText(sb.toString());
        }
    }
}
