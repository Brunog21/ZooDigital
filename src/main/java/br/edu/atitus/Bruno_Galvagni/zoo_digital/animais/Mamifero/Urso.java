package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class Urso extends Mamifero implements Predador, Corredor, Nadador {

    public Urso(String nome, String especie, int idade, boolean temPelo) {
        super(nome, especie, idade, true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está rugindo!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo mel e peixes.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando salmão no rio.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo em alta velocidade pela floresta!");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando habilmente contra a correnteza do rio.");
    }
}

