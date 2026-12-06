package com.example.aula25;

public class MainCalculo {

 public static void main(String[] args) {

        Calculo soma = (a, b) -> a + b;
        Calculo multiplicacao = (a, b) -> a * b;
        Calculo maiorQue = (a, b) -> Math.max(a, b);

         int a = 10;
         int b = 5;
    

       System.out.println("Soma: " + soma.calcular(a,b));
       System.out.println("Multiplicação: " + multiplicacao.calcular(a,b));
       System.out.println("Maior: " +  maiorQue.calcular(a,b));
}
}