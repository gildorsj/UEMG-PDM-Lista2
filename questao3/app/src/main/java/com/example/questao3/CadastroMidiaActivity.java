package com.example.questao3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.questao3.model.MidiaStore;
import com.example.questao3.model.Musica;
import com.example.questao3.model.Podcast;
import com.example.questao3.model.Video;

public class CadastroMidiaActivity extends AppCompatActivity {

    private EditText edtTitulo, edtAno, edtCampo1, edtCampo2;
    private RadioGroup rgTipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_midia);

        rgTipo = findViewById(R.id.rgTipo);
        edtTitulo = findViewById(R.id.edtTitulo);
        edtAno = findViewById(R.id.edtAno);
        edtCampo1 = findViewById(R.id.edtCampo1);
        edtCampo2 = findViewById(R.id.edtCampo2);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);

        // Atualiza os hints dos campos conforme o tipo selecionado
        rgTipo.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMusica) {
                edtCampo1.setHint("Artista");
                edtCampo2.setHint("Álbum");
                edtCampo2.setInputType(android.text.InputType.TYPE_CLASS_TEXT);
            } else if (checkedId == R.id.rbVideo) {
                edtCampo1.setHint("Diretor");
                edtCampo2.setHint("Duração (minutos)");
                edtCampo2.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
            } else if (checkedId == R.id.rbPodcast) {
                edtCampo1.setHint("Anfitrião");
                edtCampo2.setHint("Número do episódio");
                edtCampo2.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
            }
            edtCampo1.setText("");
            edtCampo2.setText("");
        });

        btnCadastrar.setOnClickListener(v -> cadastrar());
    }

    private void cadastrar() {
        String titulo = edtTitulo.getText().toString().trim();
        String anoStr = edtAno.getText().toString().trim();
        String campo1 = edtCampo1.getText().toString().trim();
        String campo2 = edtCampo2.getText().toString().trim();

        if (titulo.isEmpty() || anoStr.isEmpty() || campo1.isEmpty() || campo2.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        int ano = Integer.parseInt(anoStr);
        int checkedId = rgTipo.getCheckedRadioButtonId();

        if (checkedId == R.id.rbMusica) {
            MidiaStore.getInstance().adicionarMidia(
                new Musica(titulo, ano, campo1, campo2)
            );
            Toast.makeText(this, "Música cadastrada com sucesso!", Toast.LENGTH_SHORT).show();

        } else if (checkedId == R.id.rbVideo) {
            int duracao = Integer.parseInt(campo2);
            MidiaStore.getInstance().adicionarMidia(
                new Video(titulo, ano, campo1, duracao)
            );
            Toast.makeText(this, "Vídeo cadastrado com sucesso!", Toast.LENGTH_SHORT).show();

        } else if (checkedId == R.id.rbPodcast) {
            int episodio = Integer.parseInt(campo2);
            MidiaStore.getInstance().adicionarMidia(
                new Podcast(titulo, ano, campo1, episodio)
            );
            Toast.makeText(this, "Podcast cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
