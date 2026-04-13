package com.example.questao3.model;

public class Podcast extends Midia {
    private String anfitriao;
    private int episodio;

    public Podcast(String titulo, int ano, String anfitriao, int episodio) {
        super(titulo, ano);
        this.anfitriao = anfitriao;
        this.episodio = episodio;
    }

    public String getAnfitriao() {
        return anfitriao;
    }

    public int getEpisodio() {
        return episodio;
    }

    @Override
    public String reproduzir() {
        return "Tocando podcast: Episódio " + episodio + " de " + getTitulo() + " com " + anfitriao;
    }

    @Override
    public String exibirDetalhes() {
        return "=== Podcast ===\n"
             + "Título: " + getTitulo() + "\n"
             + "Ano: " + getAno() + "\n"
             + "Anfitrião: " + anfitriao + "\n"
             + "Episódio: " + episodio;
    }
}
