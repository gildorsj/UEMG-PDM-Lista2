package com.example.questao3.model;

public class Musica extends Midia {
    private String artista;
    private String album;

    public Musica(String titulo, int ano, String artista, String album) {
        super(titulo, ano);
        this.artista = artista;
        this.album = album;
    }

    public String getArtista() {
        return artista;
    }

    public String getAlbum() {
        return album;
    }

    @Override
    public String reproduzir() {
        return "Tocando música: " + getTitulo() + " de " + artista;
    }

    @Override
    public String exibirDetalhes() {
        return "=== Música ===\n"
             + "Título: " + getTitulo() + "\n"
             + "Ano: " + getAno() + "\n"
             + "Artista: " + artista + "\n"
             + "Álbum: " + album;
    }
}
