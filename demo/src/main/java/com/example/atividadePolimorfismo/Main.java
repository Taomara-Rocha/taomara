package com.example.atividadePolimorfismo;

public class Main {

     public static void main(String[] args) {
        Professora flora = new Professora();
        flora.nome = "Flora";
        flora.idade = 30;
        flora.disciplina = "Java e IA";

        Aluna ana = new Aluna();
        ana.nome = "Ana";
        ana.idade = 20;
        ana.curso = "Java";

        flora.apresentar();
        ana.apresentar();

        flora.lancarNota("Ana", 9.5);
        ana.estudar();
    }

    Pessoa bia = new Estagiaria();
        bia.nome = "Bia";
        bia.idade = 22;
        bia.apresentar();

        mostrarFicha(flora);
        mostrarFicha(ana);
        mostrarFicha(bia);
    }



