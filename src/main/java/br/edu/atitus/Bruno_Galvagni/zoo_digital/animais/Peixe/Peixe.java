package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;

public abstract class Peixe extends Animal {
    private String tipoAgua;

    
    public Peixe(String nome, String especie, int idade, String tipoAgua) {
        super(nome, "Peixe", idade);
        this.tipoAgua = tipoAgua;
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        this.tipoAgua = tipoAgua;
    }

}
