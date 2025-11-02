package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class PeixePedra extends Peixe implements Predador, Nadador {

    public PeixePedra(String nome, String especie, int idade, String tipoAgua) {
        super(nome, especie, idade, tipoAgua);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " (fica imóvel como uma pedra)");
    }


    @Override
    public void comer() {
        System.out.println(getNome() + " está engolindo um peixe que se aproximou demais.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está camuflado no fundo do mar, esperando uma presa.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está se movendo lentamente pelo fundo, quase se arrastando.");
    }
}

