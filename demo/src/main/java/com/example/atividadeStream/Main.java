package com.example.atividadeStream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // 1 - Filtrar pares
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> pares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Pares: " + pares);

        // 2 - Map pra maiúsculo
        List<String> frutas = Arrays.asList("maçã", "banana", "laranja", "uva");

        frutas.stream()
                .map(fruta -> fruta.toUpperCase())
                .forEach(fruta -> System.out.println(fruta));

        // 3 - Filtrar cidades com S e contar
        List<String> cidades = Arrays.asList("São Paulo", "Rio de Janeiro", "Salvador", "Santos", "Belo Horizonte", "Sorocaba");

        long quantidade = cidades.stream()
                .filter(cidade -> cidade.startsWith("S"))
                .count();

        System.out.println("Cidades com S: " + quantidade);
    }
}
