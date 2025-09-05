package br.com.etechas.locadora.models;

import br.com.etechas.locadora.enums.CategoriaCarro;

public class Aluguel {
    private Cliente cliente;
    private int dias;
    private Carro carro;

    public Aluguel(Cliente cliente, int dias, Carro carro) {
        this.cliente = cliente;
        this.dias = dias;
        this.carro = carro;
    }

    public double calcularValor() {
        if (carro.getCategoria() == null) {
            throw new IllegalArgumentException("Categoria do carro não pode ser nula.");
        }
        switch (carro.getCategoria()) {
            case POPULAR:
                return 100 * dias;
            case SEDAN:
                return 150 * dias;
            case SUV:
                return 200 * dias;
            case LUXO:
                return 350 * dias;
        }
        throw new IllegalArgumentException("Categoria de carro inválida.");
    }

}
