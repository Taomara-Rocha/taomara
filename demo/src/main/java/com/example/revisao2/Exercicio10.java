package com.example.revisao2;

public class Exercicio10 {

//Boas vindas
     public static void main(String[] args) {
        mostrarBoasVindas();
    }

    static void mostrarBoasVindas() {
        System.out.println("Seja bem-vinda ao Java!");
    }
    
    //saudação

    public static void main(String[] args) {
        saudacao("Taomara");
        saudacao("Ana");
        saudacao("Bia");
    }


    static void saudacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }

    //Dobro
    public static void main(String[] args) {
        int resultado = dobro(5);
        System.out.println("Dobro: " + resultado);
    }

    static int dobro(int numero) {
        return numero * 2;
    }

    //Calcular média

    public static void main(String[] args) {
        double media = calcularMedia(8.5, 9.0);
        System.out.printf("Média: %.2f", media);
    }

    static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    //ehPar

    public static void main(String[] args) {
        if (ehPar(10)) {
            System.out.println("É par!");
        } else {
            System.out.println("É ímpar!");
        }
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    //2 métodos, mesmo nome

    public static void main(String[] args) {
        System.out.println(somar(2, 3));       // chama o de 2 números
        System.out.println(somar(2, 3, 4));    // chama o de 3 números
    }

    static int somar(int a, int b) {
        return a + b;
    }

    static int somar(int a, int b, int c) {
        return a + b + c;
    }

    //Desafio

    public static void main(String[] args) {
        liberarEntrada(17);
        liberarEntrada(20);
    }

    static boolean ehMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    static void liberarEntrada(int idade) {
        if (ehMaiorDeIdade(idade)) {
            System.out.println("Pode entrar!");
        } else {
            System.out.println("Não pode entrar!");
        }

}
