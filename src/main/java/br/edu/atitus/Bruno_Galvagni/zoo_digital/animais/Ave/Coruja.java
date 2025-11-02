package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Voador;

public class Coruja extends Ave implements Predador, Voador {

    public Coruja(String nome, String especie, int idade, String corPenas) {
        super(nome, especie, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está piando suavemente na noite.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo um pequeno roedor.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está voando silenciosamente, procurando ratos no escuro.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está batendo as asas sem fazer barulho, em voo de caça.");
    }
}

