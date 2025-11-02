package br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;

public abstract class Ave extends Animal {

    public Ave(String nome, String especie, int idade, String corPenas) {
        super(nome, "Ave", idade);
        this.corPenas = corPenas;
        //TODO Auto-generated constructor stub
    }

    private String corPenas;

    public String getCorPenas() {
        return corPenas;
    }

    public void setCorPenas(String corPenas) {
        this.corPenas = corPenas;
    }
    
    public void botar(){
        System.out.println(this.getNome() + " está botando");
    }
}
