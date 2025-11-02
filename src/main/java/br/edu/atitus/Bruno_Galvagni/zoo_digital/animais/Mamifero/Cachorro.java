package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

public class Cachorro extends Mamifero implements Predador, Corredor, Nadador {

    public Cachorro(String nome, String especie, int idade, boolean temPelo) {
        super(nome, especie, idade, true);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void emitirSom(){
        System.out.println(getNome() + " está latindo");
    }

    @Override
    public void comer(){
        System.out.println(getNome() + "está comendo");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando a meia que roubou.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo atrás de uma bola!");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando (estilo " + '"' + "cachorrinho" + '"' + ").");
    }
}