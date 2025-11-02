package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Voador;


public class Tucano extends Ave implements Voador {

    public Tucano(String nome, String especie, int idade, String corPenas) {
        super(nome, especie, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está " + '"' + "cantando" + '"' + " (um som que parece um coaxar de sapo).");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo frutas com seu bico grande.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " está voando de forma desajeitada, mas efetiva, com seu bico pesado.");
    }
}
