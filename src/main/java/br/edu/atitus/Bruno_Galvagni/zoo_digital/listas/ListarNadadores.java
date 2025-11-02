package br.edu.atitus.Bruno_Galvagni.zoo_digital.listas;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.comportamentos.Nadador;

import java.util.List;

public class ListarNadadores {

    public static void executar(List<Animal> listaAnimais) {
        System.out.println("--- Animais Nadadores ---");
        int count = 0;
        for (Animal animal : listaAnimais) {
            if (animal instanceof Nadador nadador) {
                System.out.println("Nome: " + animal.getNome());
                nadador.nadar();
                System.out.println("--------------------");
                count++;
            }
        }
        if (count == 0) System.out.println("Nenhum animal nadador encontrado.");
    }
}
