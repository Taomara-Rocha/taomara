package com.example.petshop;

public class Vacina implements Servico {

    @Override
    public void executar(String nomeDoPet) {
    
        System.out.println("Levando " + nomeDoPet + " para vacina");
    }

}
