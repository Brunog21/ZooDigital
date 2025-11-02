package br.edu.atitus.Bruno_Galvagni.zoo_digital.listas;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Predador;

import java.util.List;

public class ListarPredadores {

    public static void executar(List<Animal> listaAnimais) {
        System.out.println("--- Animais Predadores ---");
        int count = 0;
        for (Animal animal : listaAnimais) {
            if (animal instanceof Predador predador) {
                System.out.println("Nome: " + animal.getNome());
                predador.cacar();
                System.out.println("--------------------");
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal predador encontrado.");
    }
}
