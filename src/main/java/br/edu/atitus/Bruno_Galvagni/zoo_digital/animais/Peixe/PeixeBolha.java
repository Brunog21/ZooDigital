package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;

public class PeixeBolha extends Peixe implements Nadador {

    public PeixeBolha(String nome, String especie, int idade, String tipoAgua) {
        super(nome, especie, idade, tipoAgua);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " (não emite som, apenas... flutua)");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo pequenos crustáceos que flutuam até sua boca.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está flutuando com o mínimo esforço, parecendo uma bolha gelatinosa.");
    }
}

