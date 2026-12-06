package com.example.aula25;

public class MainSaudacao {

    public static void main(String[] args) {

        //Saudacao Saudacao = new Saudacao() {
            //System.out.println("Oi!");
        
        Saudacao saudacao = () -> System.out.println("Oi!"); //
        saudacao.executar();

}
        
    }


