package com.example.petshop;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;


public class Petshop {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        List<Pet> pets = new ArrayList<>();
        Queue<String> fila = new ArrayDeque<>();

        List<Servico> servicos = new ArrayList<>();
        servicos.add(new Banho());
        servicos.add(new Tosa());
        servicos.add(new Consulta());
        servicos.add(new Vacina());

        pets.add(cadastrarPet());

        int opcao;

        do {
            mostrarMenu();

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1 -> pets.add(cadastrarPet());

                    case 2 -> listarPets(pets);

                    case 3 -> buscarPet(pets);

                    case 4 -> mostrarEspecies(pets);

                    case 5 -> entrarNaFila(fila);

                    case 6 -> atenderFila(fila);

                    case 7 -> executarServicos(servicos);

                    case 8 -> mostrarQuantidade(pets);

                    case 9 -> buscarPorPorte(pets);

                    case 0 -> System.out.println("Programa encerrado.");

                    default -> System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números.");
                opcao = -1;
            }

        } while (opcao != 0);
    }

    private static void mostrarMenu() {

        System.out.println("\n=== PETSHOP ===");
        System.out.println("1 - Cadastrar novo pet");
        System.out.println("2 - Listar pets");
        System.out.println("3 - Buscar pet pelo nome");
        System.out.println("4 - Mostrar espécies cadastradas");
        System.out.println("5 - Entrar na fila de banho");
        System.out.println("6 - Atender próximo pet");
        System.out.println("7 - Executar serviços");
        System.out.println("8 - Mostrar quantidade de pets");
        System.out.println("9 - Listar pets por porte");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private static Pet cadastrarPet() {

        System.out.print("Nome do pet: ");
        String nome = sc.nextLine();

        System.out.print("Espécie: ");
        String especie = sc.nextLine();

        Pet pet;

        switch (especie.toLowerCase()) {
            case "cachorro":
                pet = new Cachorro();
                break;

            case "gato":
                pet = new Gato();
                break;

            default:
                pet = new Pet();
        }

        pet.nome = nome;
        pet.especie = especie;

        System.out.print("Peso (kg): ");
        pet.peso = Double.parseDouble(sc.nextLine());

        pet.porte = pet.definirPorte();

        System.out.println("Pet cadastrado com sucesso!");
        pet.emitirSom();

        return pet;
    }

    private static void listarPets(List<Pet> pets) {

        if (pets.isEmpty()) {
            System.out.println("Nenhum pet cadastrado.");
            return;
        }

        for (Pet pet : pets) {

            mostrarFicha(pet, "FICHA DO PET");

            pet.emitirSom();

            if (pet instanceof Cachorro cachorro) {
                cachorro.buscarBolinha();
            }

            System.out.println();
        }
    }

    private static void buscarPet(List<Pet> pets) {

        System.out.print("Nome do pet: ");
        String busca = sc.nextLine();

        for (Pet pet : pets) {

            if (pet.nome.equalsIgnoreCase(busca)) {

                System.out.printf(
                        "%s (%s) - %.1f kg - Porte %s%n",
                        pet.nome,
                        pet.especie,
                        pet.peso,
                        pet.porte
                );

                return;
            }
        }

        System.out.println("Pet não encontrado.");
    }

    private static void mostrarEspecies(List<Pet> pets) {

        Set<String> especies = new HashSet<>();

        for (Pet pet : pets) {
            especies.add(pet.especie);
        }

        System.out.println("\n--- ESPÉCIES CADASTRADAS ---");

        for (String especie : especies) {
            System.out.println("- " + especie);
        }

        System.out.println("Total: " + especies.size());
    }

    private static void entrarNaFila(Queue<String> fila) {

        System.out.print("Nome do pet: ");
        String nome = sc.nextLine();

        fila.offer(nome);

        System.out.println(nome + " entrou na fila.");
    }

    private static void atenderFila(Queue<String> fila) {

        if (fila.isEmpty()) {
            System.out.println("Fila vazia.");
            return;
        }

        String proximo = fila.poll();

        System.out.println("Atendendo: " + proximo);
    }

    private static void executarServicos(List<Servico> servicos) {

        System.out.print("Nome do pet: ");
        String nome = sc.nextLine();

        for (Servico servico : servicos) {
            servico.executar(nome);
        }
    }

    private static void mostrarQuantidade(List<Pet> pets) {

        System.out.println(
                "Total de pets cadastrados: " + pets.size()
        );
    }

    private static void buscarPorPorte(List<Pet> pets) {

        System.out.print("Informe o porte: ");
        String porte = sc.nextLine();

        boolean encontrou = false;

        for (Pet pet : pets) {

            if (pet.porte.equalsIgnoreCase(porte)) {

                System.out.printf(
                        "%s (%s) - %.1f kg - %s%n",
                        pet.nome,
                        pet.especie,
                        pet.peso,
                        pet.porte
                );

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum pet encontrado.");
        }
    }

    static void mostrarFicha(Pet pet) {

        System.out.println("Nome: " + pet.nome);
    }

    static void mostrarFicha(Pet pet, String titulo) {

        System.out.println("\n=== " + titulo + " ===");
        System.out.println("Nome: " + pet.nome);
        System.out.println("Espécie: " + pet.especie);
        System.out.println("Peso: " + pet.peso + " kg");
        System.out.println("Porte: " + pet.porte);
    }
}