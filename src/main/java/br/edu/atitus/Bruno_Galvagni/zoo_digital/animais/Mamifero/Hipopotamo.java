package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;


public class Hipopotamo extends Mamifero implements Nadador{

    public Hipopotamo(String nome, String especie, int idade, boolean temPelo) {
        super(nome, especie, idade, false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está grunhindo alto!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo grama na beira do rio.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está boiando e se movendo graciosamente na água.");
    }
}
