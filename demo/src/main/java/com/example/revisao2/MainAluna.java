package com.example.revisao2;

public class MainAluna {

    public static void main(String[] args) {
        Aluna a1 = new Aluna();
        a1.nome = "Taomara";
        a1.nota1 = 8.0;
        a1.nota2 = 9.0;
        a1.media = (a1.nota1 + a1.nota2) / 2;

        System.out.println("Nome: " + a1.nome);
        System.out.println("Nota 1: " + a1.nota1);
        System.out.println("Nota 2: " + a1.nota2);
        System.out.println("Média: " + a1.media);
    }

}
