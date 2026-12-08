package com.example.atividadeLambda2;

import java.util.Random;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        // 1 - Runnable: nada entra, nada sai
        Runnable acao = () -> System.out.println("Executando tarefa");
        acao.run();

        Runnable acao2 = () -> System.out.println("Executando segunda tarefa");
        acao2.run();

        // 2 - Consumer: entra algo, nada sai
        Consumer<String> saudacao = (nome) -> System.out.println("Olá, " + nome);
        saudacao.accept("Flora");

        Consumer<String> maiusculo = (nome) -> System.out.println(nome.toUpperCase());
        maiusculo.accept("Flora");

        // 3 - Supplier: nada entra, algo sai
        Supplier<String> avisoSistema = () -> "Aviso: O sistema está online!";
        System.out.println(avisoSistema.get());

        Supplier<Integer> geradorNumero = () -> new Random().nextInt(100);
        System.out.println("Primeira chamada: " + geradorNumero.get());
        System.out.println("Segunda chamada: " + geradorNumero.get());

        // 4 - Predicate: entra algo, sai boolean
        Predicate<Integer> maiorQueDez = (numero) -> numero > 10;
        System.out.println("O número 5 é maior que 10? " + maiorQueDez.test(5));
        System.out.println("O número 15 é maior que 10? " + maiorQueDez.test(15));

        Predicate<String> textoVazio = (texto) -> texto.isEmpty();
        System.out.println("A String \"\" está vazia? " + textoVazio.test(""));
        System.out.println("A String \"Java\" está vazia? " + textoVazio.test("Java"));

        // 5 - Function: entra um tipo, sai outro
        Function<Integer, String> formatarNota = (numero) -> "Nota fiscal nº: " + numero;
        System.out.println(formatarNota.apply(1542));

        Function<String, Integer> contarLetras = (palavra) -> palavra.length();
        System.out.println("A palavra 'Professor' tem " + contarLetras.apply("Professor") + " letras.");
    }
}

