package com.example.questao3.model;

public class Video extends Midia {
    private String diretor;
    private int duracao;

    public Video(String titulo, int ano, String diretor, int duracao) {
        super(titulo, ano);
        this.diretor = diretor;
        this.duracao = duracao;
    }

    public String getDiretor() {
        return diretor;
    }

    public int getDuracao() {
        return duracao;
    }

    @Override
    public String reproduzir() {
        return "Reproduzindo vídeo: " + getTitulo() + " dirigido por " + diretor;
    }

    @Override
    public String exibirDetalhes() {
        return "=== Vídeo ===\n"
             + "Título: " + getTitulo() + "\n"
             + "Ano: " + getAno() + "\n"
             + "Diretor: " + diretor + "\n"
             + "Duração: " + duracao + " minutos";
    }
}
