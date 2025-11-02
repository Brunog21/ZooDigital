package br.edu.atitus.Bruno_Galvagni.zoo_digital;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.*;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.listas.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    private static List<Animal> listaAnimais = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menuLoop();
    }

    private static void menuLoop() {
        boolean executando = true;

        while (executando) {
            exibirMenu();
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarAnimal();
                    break;
                case 2:
                    listarAnimais();
                    break;
                case 3:
                    listarCorredores();
                    break;
                case 4:
                    listarNadadores();
                    break;
                case 5:
                    listarVoadores();
                    break;
                case 6:
                    listarPredadores();
                    break;
                case 7:
                    exibirTotal();
                    break;
                case 0:
                    executando = false;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
        }
    }

    private static void exibirMenu() {
        System.out.println("--- Bem-vindo ao Zoo Digital ---");
        System.out.println("1. Cadastrar Animal");
        System.out.println("2. Listar Todos os Animais ");
        System.out.println("3. Listar Animais Corredores");
        System.out.println("4. Listar Animais Nadadores");
        System.out.println("5. Listar Animais Voadores");
        System.out.println("6. Listar Animais Predadores");
        System.out.println("7. Exibir Total de Animais");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarAnimal() {
        CadastrarAnimal.executar(scanner, listaAnimais);
    }

    private static void listarAnimais() {
        ListarAnimais.executar(listaAnimais);
    }

    private static void listarCorredores() {
        ListarCorredores.executar(listaAnimais);
    }

    private static void listarNadadores() {
        ListarNadadores.executar(listaAnimais);
    }

    private static void listarVoadores() {
        ListarVoadores.executar(listaAnimais);
    }

    private static void listarPredadores() {
        ListarPredadores.executar(listaAnimais);
    }

    private static void exibirTotal() {
        System.out.println("Total de animais cadastrados no Zoo: " + Animal.getContador());
    }

}