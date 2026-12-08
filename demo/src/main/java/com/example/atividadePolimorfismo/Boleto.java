package com.example.atividadePolimorfismo;

public class Boleto implements MeioDePagamento {

@Override
    public void pagar(double valor) {
        System.out.printf("Gerando boleto de R$ %.2f - vence em 3 dias.%n", valor);
    }
}
