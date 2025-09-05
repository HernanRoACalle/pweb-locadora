package br.com.etechas.locadora.teste;

import br.com.etechas.locadora.enums.CategoriaCarro;
import br.com.etechas.locadora.models.Aluguel;
import br.com.etechas.locadora.models.Carro;
import br.com.etechas.locadora.models.Cliente;

public class Testee {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Ronaldo","12345678911","999999999");
        Cliente c2 = new Cliente("Ronaldinho","12345678910","99999997");
        Carro ca1 = new Carro("abc-1234","Opala",true, CategoriaCarro.LUXO,2002);
        Carro ca2 = new Carro("","",true,CategoriaCarro.POPULAR,2022);
        Carro ca3 = new Carro("","",true,CategoriaCarro.SUV,2003);
        Aluguel a1 = new Aluguel(c1,20,ca1);
        Aluguel a2 = new Aluguel(c2,20,ca1);

        System.out.println("Aluguel 1:");
        System.out.println("Cliente: " + c1.getNome());
        System.out.println("Carro: " + ca1.getModelo());
        System.out.println("Valor: R$ " + a1.calcularValor());

        System.out.println("Aluguel 2:");
        System.out.println("Cliente: " + c2.getNome());
        System.out.println("Carro: " + ca1.getModelo());
        System.out.println("Valor: R$ " + a2.calcularValor());


    }
}
