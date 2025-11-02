package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;

public class Casuar extends Ave implements Corredor, Nadador {

    public Casuar(String nome, String especie, int idade, String corPenas) {
        super(nome, especie, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está emitindo um som grave e profundo, como um trovão.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo frutas que caíram no chão da floresta.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo em alta velocidade pela floresta!");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está atravessando o rio a nado.");
    }
}

