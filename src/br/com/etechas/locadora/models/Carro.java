package br.com.etechas.locadora.models;

import br.com.etechas.locadora.enums.CategoriaCarro;

public class Carro {
    private String placa;
    private String modelo;
    private int ano;
    private boolean disponivel;
    private CategoriaCarro categoria;

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public CategoriaCarro getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaCarro categoria) {
        this.categoria = categoria;
    }

    public Carro(String placa, String modelo, boolean disponivel, CategoriaCarro categoria, int ano) {
        this.placa = placa;
        this.modelo = modelo;
        this.disponivel = disponivel;
        this.categoria = categoria;
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Carro{" +
                "placa='" + placa + '\'' +
                ", modelo='" + modelo + '\'' +
                ", ano=" + ano +
                ", disponivel=" + disponivel +
                ", categoria=" + categoria +
                '}';
    }
}
