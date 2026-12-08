package com.example.atividadePolimorfismo;

public class Pix implements MeioDePagamento{

     @Override
    public void pagar(double valor) {
        System.out.printf("Pagando R$ %.2f via Pix - instantâneo!%n", valor);
    }
}
