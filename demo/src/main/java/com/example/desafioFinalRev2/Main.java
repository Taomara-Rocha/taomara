package com.example.desafioFinalRev2;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Filme[] filmes = new Filme[5]; // regra: array de 5
        int total = 0; // contador de quantos foram cadastrados de verdade
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== MEU CATÁLOGO ===");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Listar filmes");
            System.out.println("3 - Buscar por título");
            System.out.println("4 - Estatísticas");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine(); // LIMPA o enter, senão pula o título!

                switch (opcao) {
                    case 1:
                        // 1 - CADASTRAR
                        if (total >= filmes.length) {
                            System.out.println("Catálogo cheio! Não dá pra cadastrar mais.");
                            break;
                        }

                        filmes[total] = new Filme(); // CRIA o filme na posição!

                        System.out.print("Título: ");
                        filmes[total].titulo = sc.nextLine();

                        System.out.print("Gênero: ");
                        filmes[total].genero = sc.nextLine().toUpperCase(); // já guarda em maiúsculo

                        System.out.print("Nota (0 a 10): ");
                        filmes[total].nota = sc.nextDouble();
                        sc.nextLine();

                        // classificação vem do método
                        filmes[total].classificacao = classificar(filmes[total].nota);

                        total++;
                        System.out.println("Filme cadastrado!");
                        break;

                    case 2:
                        // 2 - LISTAR
                        if (total == 0) {
                            System.out.println("Nenhum filme cadastrado ainda.");
                        } else {
                            for (int i = 0; i < total; i++) { // usa total, não length!
                                System.out.printf("%s [%s] - Nota %.1f - %s\n",
                                    filmes[i].titulo, filmes[i].genero, filmes[i].nota, filmes[i].classificacao);
                            }
                        }
                        break;

                    case 3:
                        // 3 - BUSCAR
                        System.out.print("Digite o título: ");
                        String busca = sc.nextLine();
                        boolean achou = false;

                        for (int i = 0; i < total; i++) {
                            if (filmes[i].titulo.equalsIgnoreCase(busca)) {
                                System.out.printf("%s [%s] - Nota %.1f - %s\n",
                                    filmes[i].titulo, filmes[i].genero, filmes[i].nota, filmes[i].classificacao);
                                achou = true;
                            }
                        }
                        if (!achou) {
                            System.out.println("Filme não encontrado!");
                        }
                        break;

                    case 4:
                        // 4 - ESTATÍSTICAS
                        if (total == 0) {
                            System.out.println("Nenhum filme cadastrado.");
                        } else {
                            double soma = 0;
                            int qtdOtimos = 0;
                            int posMelhor = 0; // guarda a POSIÇÃO, não só a nota!

                            for (int i = 0; i < total; i++) {
                                soma += filmes[i].nota;
                                if (filmes[i].classificacao.equals("Ótimo")) {
                                    qtdOtimos++;
                                }
                                if (filmes[i].nota > filmes[posMelhor].nota) {
                                    posMelhor = i;
                                }
                            }

                            double media = soma / total;
                            System.out.println("Total de filmes: " + total);
                            System.out.printf("Média das notas: %.2f\n", media);
                            System.out.println("Melhor filme: " + filmes[posMelhor].titulo);
                            System.out.println("Filmes ótimos: " + qtdOtimos + " de " + total);
                        }
                        break;

                    case 5:
                        System.out.println("Tchau! Até o próximo filme! 🍿");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                sc.nextLine(); // LIMPA a letra, senão vira loop infinito!
                opcao = 0; // pra não sair do while
            }
        }
        sc.close();
    }

    // MÉTODO que calcula a classificação
    static String classificar(double nota) {
        if (nota >= 8) {
            return "Ótimo";
        } else if (nota >= 5) {
            return "Bom";
        } else {
            return "Ruim";
        }
    }
}
