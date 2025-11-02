package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class Golfinho extends Mamifero implements Predador, Nadador {

    public Golfinho(String nome, String especie, int idade, boolean temPelo) {
        super(nome, especie, idade, false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está assoviando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo peixes.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está usando seu sonar para caçar.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando em alta velocidade, saltando fora d'água!");
    }
}