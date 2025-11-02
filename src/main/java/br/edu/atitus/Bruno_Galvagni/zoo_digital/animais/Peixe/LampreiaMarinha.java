package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class LampreiaMarinha extends Peixe implements Predador, Nadador {

    public LampreiaMarinha(String nome, String especie, int idade, String tipoAgua) {
        super(nome, especie, idade, tipoAgua);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " (Se move sinuosamente)");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está sugando os fluidos corporais de um peixe hospedeiro.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está procurando um peixe grande para se fixar com sua boca.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando com um movimento ondulante, como uma enguia.");
    }
}

