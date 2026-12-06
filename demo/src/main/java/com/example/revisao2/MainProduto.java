package com.example.revisao2;

public class MainProduto {

     public static void main(String[] args) {
        Produto prod = new Produto();
        prod.nome = "Caneta";
        prod.preco = 2.50;
        prod.quantidade = 10;

        double total = prod.preco * prod.quantidade;
        System.out.println("Produto: " + prod.nome);
        System.out.println("Total em estoque: R$ " + total);
    }

}
