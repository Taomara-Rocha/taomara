package com.example.revisao2;

public class MainJogadora {

    public static void main(String[] args) {
        Jogadora j1 = new Jogadora();
        j1.nome = "Marta";
        j1.pontos = 15;

        Jogadora j2 = new Jogadora();
        j2.nome = "Debinha";
        j2.pontos = 22;

        Jogadora j3 = new Jogadora();
        j3.nome = "Bia";
        j3.pontos = 18;

        // começa achando que a primeira é a melhor
        String melhorNome = j1.nome;
        int maiorPontos = j1.pontos;

        if (j2.pontos > maiorPontos) {
            maiorPontos = j2.pontos;
            melhorNome = j2.nome;
        }

        if (j3.pontos > maiorPontos) {
            maiorPontos = j3.pontos;
            melhorNome = j3.nome;
        }

        System.out.println("A melhor é " + melhorNome + " com " + maiorPontos + " pontos!");
    }
}

