package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class Naja extends Reptil implements Predador, Corredor, Nadador {

    public Naja(String nome, String especie, int idade, boolean temEscamas) {
        super(nome, especie, idade, temEscamas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando e expandindo seu capelo!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está engolindo um pequeno roedor.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está dando um bote rápido e injetando peçonha.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está rastejando rapidamente pela grama.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando com o corpo ondulando na água.");
    }
}
