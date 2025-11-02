package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Voador;


public class Urubu extends Ave implements Predador, Voador {

    public Urubu(String nome, String especie, int idade, String corPenas) {
        super(nome, especie, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está grasnando alto.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo carniça.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está planando alto, procurando carcaças no chão.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está usando as correntes de ar quente para planar em círculos.");
    }
}
