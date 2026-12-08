package com.example.atividadePolimorfismo;

public class MainCalculadora {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        double areaQuadrado = calc.calcularArea(5.0);
        double areaRetangulo = calc.calcularArea(4.0, 6.0);
        double areaCirculo = calc.calcularArea(3);

        System.out.println("Quadrado: " + areaQuadrado);
        System.out.println("Retângulo: " + areaRetangulo);
        System.out.println("Círculo: " + areaCirculo);
    }

    //public static void main(String[] args) {
        Painel painel = new Painel();

        painel.exibir("Olá, Taomara!");
        painel.exibir(10);
        painel.exibir(true);
        painel.exibir(9.5);
    }



