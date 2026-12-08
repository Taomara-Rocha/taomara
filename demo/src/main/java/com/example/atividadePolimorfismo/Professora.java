package com.example.atividadePolimorfismo;

public class Professora extends Pessoa {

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

     public String disciplina;

    public void lancarNota(String aluna, double nota) {
        System.out.printf("%s lançou nota %.1f para %s%n", nome, nota, aluna);
    }

    @Override
    // SEM @Override, com 1 parâmetro a mais não apresentou erro
    void apresentar(String cargo) {
        System.out.println("Oi, sou " + nome + ", " + cargo);
    }

}

