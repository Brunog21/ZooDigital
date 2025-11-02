package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;

public abstract class Mamifero extends Animal {
    private boolean temPelo;

    public Mamifero(String nome, String especie, int idade, boolean temPelo) {
        super(nome, "Mamifero", idade);
        this.temPelo = temPelo;
    }

    public boolean isTemPelo() {
        return temPelo;
    }

    public void setTemPelo(boolean temPelo) {
        this.temPelo = temPelo;
    }

    public void amamentar(){
        System.out.println(this.getNome() + " está amamentando seu filhotinho");
    }

}
