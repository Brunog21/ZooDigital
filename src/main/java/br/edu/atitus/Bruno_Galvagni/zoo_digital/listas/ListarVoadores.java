package br.edu.atitus.Bruno_Galvagni.zoo_digital.listas;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Voador;

import java.util.List;

public class ListarVoadores {

    public static void executar(List<Animal> listaAnimais) {
        System.out.println("--- Animais Voadores ---");
        int count = 0;
        for (Animal animal : listaAnimais) {
            if (animal instanceof Voador voador) {
                System.out.println("Nome: " + animal.getNome());
                // Downcasting
                voador.voar();
                System.out.println("--------------------");
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal voador encontrado.");
    }
}
