package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class Gavial extends Reptil implements Predador, Nadador {

    public Gavial(String nome, String especie, int idade, boolean temEscamas) {
        super(nome, especie, idade, temEscamas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando e zumbindo.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo peixes com seu focinho fino.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está esperando imóvel na água para pegar peixes com um bote lateral rápido.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando graciosamente com sua cauda poderosa.");
    }
}
