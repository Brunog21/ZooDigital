package br.edu.atitus.Bruno_Galvagni.zoo_digital.listas;

// Importa a classe Animal (para a Lista)
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Animal;
import java.util.List;

public class ListarAnimais {

    public static void executar(List<Animal> listaAnimais) {
        System.out.println("--- Lista de Todos os Animais ---");
        if (listaAnimais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return; // Retorna ao Main
        }

        for (Animal animal : listaAnimais) {
            System.out.println("Nome: " + animal.getNome() + ", Idade: " + animal.getIdade() + ", Espécie: " + animal.getEspecie());
            animal.emitirSom();
            animal.comer();
            System.out.println("--------------------");
        }
    }
}
