package com.example.aula25;

public class MainImpressora {

public static void main(String[] args) {

        Impressora maiuscula = texto ->
                System.out.println(texto.toUpperCase());

        Impressora minuscula = texto ->
                System.out.println(texto.toLowerCase());

        maiuscula.imprimir("Olá Mundo");
        minuscula.imprimir("Olá Mundo");
    }
}
