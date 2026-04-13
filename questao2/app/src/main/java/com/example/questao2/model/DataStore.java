package com.example.questao2.model;

import java.util.ArrayList;

public class DataStore {
    private static DataStore instance;
    private ArrayList<Mercadoria> mercadorias;
    private ArrayList<Servico> servicos;

    private DataStore() {
        mercadorias = new ArrayList<>();
        servicos = new ArrayList<>();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public ArrayList<Mercadoria> getMercadorias() {
        return mercadorias;
    }

    public ArrayList<Servico> getServicos() {
        return servicos;
    }

    public void cadastraMercadoria(int codigo, String nome, double peso) {
        Mercadoria m = new Mercadoria();
        m.setCodigo(codigo);
        m.setNome(nome);
        m.setPeso(peso);
        mercadorias.add(m);
    }

    public void cadastraServico(int codigo, String nome, double valorHora) {
        Servico s = new Servico();
        s.setCodigo(codigo);
        s.setNome(nome);
        s.setValorHora(valorHora);
        servicos.add(s);
    }

    public Mercadoria buscarMercadoriaPorNome(String nome) {
        for (Mercadoria m : mercadorias) {
            if (m.getNome().equalsIgnoreCase(nome)) {
                return m;
            }
        }
        return null;
    }

    public Servico buscarServicoPorNome(String nome) {
        for (Servico s : servicos) {
            if (s.getNome().equalsIgnoreCase(nome)) {
                return s;
            }
        }
        return null;
    }
}
