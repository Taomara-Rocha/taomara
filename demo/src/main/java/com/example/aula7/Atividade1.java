package com.example.aula7;

import java.util.Scanner;

public class Atividade1 {

    public static void main(String[] args) {

        String nome = "Ana Beatriz";


        //System.out.println(nome.length());
        //System.out.println(nome.toUpperCase());
        //System.out.println(nome.toLowerCase());
        //System.out.println(nome.charAt(0));
        //System.out.println(nome.contains("Beatriz"));

        //Scanner scanner = new Scanner(System.in);

       //System.out.println("Escreva uma frase:");
       //String frase = scanner.nextLine();

       //System.out.println("Escreva uma palavra:");
        //String palavra = scanner.nextLine();

        //System.out.println(frase.contains("Java"));

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome maiusculo:");
        String nomeMaiusculo = scanner.nextLine();
        
        System.out.println("Digite seu nome minusculo:");
        String nomeMinusculo = scanner.nextLine();
        
        System.out.println(nomeMinusculo.equalsIgnoreCase("Ana"));
       

    }


}
