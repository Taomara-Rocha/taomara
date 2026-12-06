package com.example.revisao2;

public class MainPet {

     public static void main(String[] args) {
        Pet p1 = new Pet();
        p1.nome = "Thor";
        p1.raca = "Labrador";
        p1.peso = 25.5;

        System.out.println("Nome: " + p1.nome);
        System.out.println("Raça: " + p1.raca);
        System.out.println("Peso: " + p1.peso);
    }


    Pet p1 = new Pet();
    p1.nome = "Thor";
    p1.raca = "Labrador";
    p1.peso = 25.5;

    Pet p2 = new Pet();
    p2.nome = "Mia";
    p2.raca = "Siamês";
    p2.peso = 4.2;

    System.out.println("--- Pet 1 ---");
    System.out.println(p1.nome + " - " + p1.raca + " - " + p1.peso);

    System.out.println("--- Pet 2 ---");
    System.out.println(p2.nome + " - " + p2.raca + " - " + p2.peso);

}

