package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil;


public class Testudinidae extends Reptil {

    public Testudinidae(String nome, String especie, int idade, boolean temEscamas) {
        super(nome, especie, idade, temEscamas);
    }


    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando baixo, escondido no casco.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo folhas e frutas.");
    }

}
