package com.example.petshop;

public class Banho implements Servico {

    @Override
    public void executar(String nomeDoPet) {
        System.out.println("Dando banho em " + nomeDoPet);
    }

}
