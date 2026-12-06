package com.example.revisao2;

import java.util.Scanner;

public class Exercicio8 {

    //Quantas letras tem
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome completo: ");
        String nome = sc.nextLine();

        System.out.println("Tem " + nome.length() + " letras");
    }

    //Maiusculo e minusculo
    Scanner sc = new Scanner(System.in);
System.out.print("Digite seu nome: ");
String nome = sc.nextLine();

System.out.println(nome.toUpperCase());
System.out.println(nome.toLowerCase());


//Primeira letra
Scanner sc = new Scanner(System.in);
System.out.print("Digite seu nome: ");
String nome = sc.nextLine();

System.out.println("Primeira letra: " + nome.charAt(0));

//Palavra aparece na frase

Scanner sc = new Scanner(System.in);
System.out.print("Digite uma frase: ");
String frase = sc.nextLine();

System.out.print("Digite uma palavra: ");
String palavra = sc.nextLine();

if (frase.contains(palavra)) {
    System.out.println("Aparece na frase!");
} else {
    System.out.println("Não aparece!");
}

//Ignorando a maiuscula

Scanner sc = new Scanner(System.in);
System.out.print("Digite o nome 1: ");
String nome1 = sc.nextLine();

System.out.print("Digite o nome 2: ");
String nome2 = sc.nextLine();

if (nome1.equalsIgnoreCase(nome2)) {
    System.out.println("São iguais!");
} else {
    System.out.println("São diferentes!");
}

//Maiusculo sem espaço

Scanner sc = new Scanner(System.in);
System.out.print("Digite seu nome: ");
String nome = sc.nextLine();

System.out.println(nome.trim().toUpperCase());

//Mini desafio

Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();

        palavra = palavra.toLowerCase(); // ignora maiúscula

        char primeira = palavra.charAt(0);
        char ultima = palavra.charAt(palavra.length() - 1);

        if (primeira == ultima) {
            System.out.println("Sim! Começa e termina com " + primeira);
        } else {
            System.out.println("Não! Começa com " + primeira + " e termina com " + ultima);
        }
    }

