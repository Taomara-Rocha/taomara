package com.example.revisao2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio11 {

    //Divisão po 0

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o 1º número: ");
        int n1 = sc.nextInt();
        System.out.print("Digite o 2º número: ");
        int n2 = sc.nextInt();

        try {
            int resultado = n1 / n2;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Não dá pra dividir por zero!");
        }
    }

    //Posição inválida no Array

    public static void main(String[] args) {
        int[] notas = {8, 6, 10, 7, 9};
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a posição (0 a 4): ");
        int pos = sc.nextInt();

        try {
            System.out.println("Nota: " + notas[pos]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Posição inválida! Só vai de 0 até 4.");
        }
    }

    //Texto no lugar de numero

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();
            System.out.println("Sua idade é " + idade);
        } catch (InputMismatchException e) {
            System.out.println("Você digitou texto! Digite só número.");
        }
    }

    //String Null

     public static void main(String[] args) {
        String nome = null;

        try {
            System.out.println(nome.length());
        } catch (NullPointerException e) {
            System.out.println("O nome está nulo, não dá pra contar as letras!");
        }
    }

    //Posição 5 array de 3

    public static void main(String[] args) {
        String[] nomes = {"Ana", "Bia", "Carlos"};

        try {
            System.out.println(nomes[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Essa posição não existe!");
        }

        System.out.println("O programa continua funcionando.");
    }

    //Mini desafio

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = {10, 20, 30};

        try {
            System.out.print("Digite uma posição (0 a 2): ");
            int pos = sc.nextInt();

            System.out.print("Digite um divisor: ");
            int divisor = sc.nextInt();

            int resultado = numeros[pos] / divisor;
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Posição inválida!");
        } catch (Exception e) {
            System.out.println("Erro genérico: " + e.getMessage());
        }
    }
}

