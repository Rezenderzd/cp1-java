package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Main {
    public static void main(String[] args) {

        Veiculo veiculo1 = new Veiculo("Carlos", "ABC-1234", 10);
        veiculo1.adicionaGasolina(-10);
        veiculo1.gastaGasolina(20);

        System.out.println("Dono: "+ veiculo1.getDono() + " | Placa: "+ veiculo1.getPlaca() + " | Gasolina: "+ veiculo1.getGasolina());
    }
}