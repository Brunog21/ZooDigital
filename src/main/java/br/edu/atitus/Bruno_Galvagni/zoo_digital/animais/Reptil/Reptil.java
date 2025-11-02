package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;

public abstract class Reptil extends Animal {

    private boolean temEscamas;

    public Reptil(String nome, String especie, int idade, boolean temEscamas) {
        super(nome, "Reptil", idade);
        this.temEscamas = temEscamas;
    }

    public boolean isTemEscamas() {
        return temEscamas;
    }

    public void setTemEscamas(boolean temEscamas) {
        this.temEscamas = temEscamas;
    }

    public void tomarSol() {
        System.out.println(this.getNome() + " está tomando sol para regular a temperatura.");
    }
}
