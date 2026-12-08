package com.example.atividadeLambda;

import com.example.aula25.Calculo;

public class Main {

    //Main Saudação
    public static void main(String[] args) {
        Saudacao s = () -> System.out.println("oi");

        s.executar();
    }

    //Main Impressora

    public static void main(String[] args) {
        Impressora maiuscula = (texto) -> System.out.println(texto.toUpperCase());
        Impressora minuscula = (texto) -> System.out.println(texto.toLowerCase());

        maiuscula.imprimir("Oi Taomara");
        minuscula.imprimir("Oi Taomara");
    }

    //Main calculo

     public static void main(String[] args) {
        Calculo soma = (a, b) -> a + b;
        Calculo multiplicacao = (a, b) -> a * b;
        Calculo maior = (a, b) -> {
            if (a > b) {
                return a;
            } else {
                return b;
            }
        };

        System.out.println("Soma: " + soma.calcular(5, 3));
        System.out.println("Multiplicação: " + multiplicacao.calcular(5, 3));
        System.out.println("Maior: " + maior.calcular(5, 3));
    }

    //Main ação

    static void repetir(Acao acao) {
        acao.executar();
        acao.executar();
    }

    public static void main(String[] args) {
        repetir(() -> System.out.println("oi"));
    }

    //Main OPeração

     static void mostrarResultado(Operacao op, int valor) {
        System.out.println(op.aplicar(valor));
    }

    public static void main(String[] args) {
        mostrarResultado((n) -> n * 2, 5);
        mostrarResultado((n) -> n * n, 5);
        mostrarResultado((n) -> -n, 5);
    }

    //Main condição

    static void executarSe(Condicao cond, int valor, Acao acao) {
        if (cond.testar(valor)) {
            acao.executar();
        }
    }

    public static void main(String[] args) {
        executarSe((n) -> n % 2 == 0, 4, () -> System.out.println("é par!"));
        executarSe((n) -> n % 2 == 0, 7, () -> System.out.println("é par!"));
    }
    
}



