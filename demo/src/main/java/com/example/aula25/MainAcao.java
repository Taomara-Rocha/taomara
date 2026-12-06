package com.example.aula25;

 //Antes eu guardava a ação e chamava. Agora eu entrego a ação e deixo o metodo decidir o que fazer com ela.


//Crie um metodo static void repetir(Acao acao) que chama acao.executar() duas vezes.
//No main, chame repetir passando uma lambda que imprime "oi".
//Repare que você não cria variável, a lambda vai direto como argumento.


public class MainAcao {

    public static void main(String[] args) {
        
    }

   Acao acao -> System.out.println("Oi");

    Acao.executar();
    Acao.executar();
}