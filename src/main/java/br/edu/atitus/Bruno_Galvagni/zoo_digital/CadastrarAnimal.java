package br.edu.atitus.Bruno_Galvagni.zoo_digital;

import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.*;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Ave.*;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero.Cachorro;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero.Golfinho;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero.Hipopotamo;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Mamifero.Urso;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe.LampreiaMarinha;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe.PeixeBolha;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe.PeixeLua;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Peixe.PeixePedra;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil.CrocodiloMarinho;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil.Gavial;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil.Naja;
import br.edu.atitus.Bruno_Galvagni.zoo_digital.animais.Reptil.Testudinidae;

import java.util.List;
import java.util.Scanner;

public class CadastrarAnimal {
    public static void executar(Scanner scanner, List<Animal> listaAnimais) {
        System.out.println("--- Cadastro de Animal ---");
        System.out.println("Qual tipo de animal deseja cadastrar?");
        System.out.println("1. Mamifero");
        System.out.println("2. Ave");
        System.out.println("3. Peixe");
        System.out.println("4. Reptil");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        Animal novoAnimal = null;
        String especie = "";

        switch (tipo) {
            case 1:
                System.out.println("Qual Mamífero?");
                System.out.println("1. Cachorro");
                System.out.println("2. Urso");
                System.out.println("3. Hipopótamo");
                System.out.println("4. Golfinho");
                System.out.print("Escolha: ");
                int tipoMamifero = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Tem pelo? (true/false): ");
                boolean temPelo = scanner.nextBoolean();
                scanner.nextLine();

                switch (tipoMamifero) {
                    case 1:
                        especie = "Cachorro";
                        novoAnimal = new Cachorro(nome, especie, idade, temPelo);
                        break;
                    case 2:
                        especie = "Urso";
                        novoAnimal = new Urso(nome, especie, idade, temPelo);
                        break;
                    case 3:
                        especie = "Hipopótamo";
                        novoAnimal = new Hipopotamo(nome, especie, idade, temPelo);
                        break;
                    case 4:
                        especie = "Golfinho";
                        novoAnimal = new Golfinho(nome, especie, idade, temPelo);
                        break;
                    default:
                        System.out.println("Mamífero inválido.");
                }
                break;

            case 2:
                System.out.println("Qual Ave?");
                System.out.println("1. Coruja");
                System.out.println("2. Gavião Real");
                System.out.println("3. Tucano");
                System.out.println("4. Urubu");
                System.out.println("5. Casuar");
                System.out.print("Escolha: ");
                int tipoAve = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Cor das penas: ");
                String corPenas = scanner.nextLine();

                switch (tipoAve) {
                    case 1:
                        especie = "Coruja";
                        novoAnimal = new Coruja(nome, especie, idade, corPenas);
                        break;
                    case 2:
                        especie = "Gavião Real";
                        novoAnimal = new GaviaoReal(nome, especie, idade, corPenas);
                        break;
                    case 3:
                        especie = "Tucano";
                        novoAnimal = new Tucano(nome, especie, idade, corPenas);
                        break;
                    case 4:
                        especie = "Urubu";
                        novoAnimal = new Urubu(nome, especie, idade, corPenas);
                        break;
                    case 5:
                        especie = "Casuar";
                        novoAnimal = new Casuar(nome, especie, idade, corPenas);
                        break;
                    default:
                        System.out.println("Ave inválida.");
                }
                break;

            case 3:
                System.out.println("Qual Peixe?");
                System.out.println("1. Peixe-Pedra");
                System.out.println("2. Peixe-Lua");
                System.out.println("3. Peixe-Bolha");
                System.out.println("4. Lampreia-Marinha");
                System.out.print("Escolha: ");
                int tipoPeixe = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Tipo de Água (Doce/Salgada): ");
                String tipoAgua = scanner.nextLine();

                switch (tipoPeixe) {
                    case 1:
                        especie = "Peixe-Pedra";
                        novoAnimal = new PeixePedra(nome, especie, idade, tipoAgua);
                        break;
                    case 2:
                        especie = "Peixe-Lua";
                        novoAnimal = new PeixeLua(nome, especie, idade, tipoAgua);
                        break;
                    case 3:
                        especie = "Peixe-Bolha";
                        novoAnimal = new PeixeBolha(nome, especie, idade, tipoAgua);
                        break;
                    case 4:
                        especie = "Lampreia-Marinha";
                        novoAnimal = new LampreiaMarinha(nome, especie, idade, tipoAgua);
                        break;
                    default:
                        System.out.println("Peixe inválido.");
                }
                break;

            case 4: // Réptil
                System.out.println("Qual Réptil?");
                System.out.println("1. Naja");
                System.out.println("2. Crocodilo-Marinho");
                System.out.println("3. Gavial");
                System.out.println("4. Testudinidae (Jabuti)");
                System.out.print("Escolha: ");
                int tipoReptil = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Tem escamas? (true/false): ");
                boolean temEscamas = scanner.nextBoolean();
                scanner.nextLine();

                switch (tipoReptil) {
                    case 1:
                        especie = "Naja";
                        novoAnimal = new Naja(nome, especie, idade, temEscamas);
                        break;
                    case 2:
                        especie = "Crocodilo-Marinho";
                        novoAnimal = new CrocodiloMarinho(nome, especie, idade, temEscamas);
                        break;
                    case 3:
                        especie = "Gavial";
                        novoAnimal = new Gavial(nome, especie, idade, temEscamas);
                        break;
                    case 4:
                        especie = "Testudinidae";
                        novoAnimal = new Testudinidae(nome, especie, idade, temEscamas);
                        break;
                    default:
                        System.out.println("Réptil inválido.");
                }
                break;

            default:
                System.out.println("Tipo inválido. Cadastro cancelado.");
        }

        if (novoAnimal != null) {
            listaAnimais.add(novoAnimal);
            System.out.println(nome + " (" + especie + ") cadastrado com sucesso!");
        } else {
            System.out.println("Falha no cadastro. Tente novamente.");
        }
    }
}