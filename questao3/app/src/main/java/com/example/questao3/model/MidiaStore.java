package com.example.questao3.model;

import java.util.ArrayList;

public class MidiaStore {
    private static MidiaStore instance;
    private ArrayList<Midia> midias;

    private MidiaStore() {
        midias = new ArrayList<>();
    }

    public static MidiaStore getInstance() {
        if (instance == null) {
            instance = new MidiaStore();
        }
        return instance;
    }

    public ArrayList<Midia> getMidias() {
        return midias;
    }

    public void adicionarMidia(Midia midia) {
        midias.add(midia);
    }

    public Midia buscarPorTitulo(String titulo) {
        for (Midia m : midias) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                return m;
            }
        }
        return null;
    }
}
