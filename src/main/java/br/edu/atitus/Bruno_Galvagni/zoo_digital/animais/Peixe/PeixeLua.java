package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;

public class PeixeLua extends Peixe implements Nadador {

    public PeixeLua(String nome, String especie, int idade, String tipoAgua) {
        super(nome, especie, idade, tipoAgua);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " (flutua placidamente)");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo águas-vivas e plâncton.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando lentamente, usando suas grandes nadadeiras dorsais.");
    }
}

