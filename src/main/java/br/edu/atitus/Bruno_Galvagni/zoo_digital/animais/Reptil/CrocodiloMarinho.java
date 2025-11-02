package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class CrocodiloMarinho extends Reptil implements Predador, Corredor, Nadador {

    public CrocodiloMarinho(String nome, String especie, int idade, boolean temEscamas) {
        super(nome, especie, idade, temEscamas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está emitindo um bramido (bellow) profundo e gutural.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está devorando uma presa na beira da água.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está submerso, esperando para dar o bote e aplicar o 'giro da morte'.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está galopando em um surto rápido para fora da água.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando poderosamente, impulsionado por sua cauda.");
    }
}
