package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Voador;

public class GaviaoReal extends Ave implements Predador, Voador {

    public GaviaoReal(String nome, String especie, int idade, String corPenas) {
        super(nome, especie, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está dando um assobio alto e penetrante!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo um macaco.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está voando silenciosamente entre as árvores, procurando preguiças e macacos.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está planando alto sobre a copa das árvores.");
    }
}

