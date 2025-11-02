package br.edu.atitus.Bruno_Galvagni.zoo_digital.listas;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Corredor;

import java.util.List;

public class ListarCorredores {

    public static void executar(List<Animal> listaAnimais) {
        System.out.println("--- Animais Corredores ---");
        int count = 0;
        for (Animal animal : listaAnimais) {
            if (animal instanceof Corredor corredor) {
                System.out.println("Nome: " + animal.getNome());

                corredor.correr();
                System.out.println("--------------------");
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal corredor encontrado.");
    }
}
