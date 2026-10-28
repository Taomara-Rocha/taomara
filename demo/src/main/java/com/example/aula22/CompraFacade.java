package com.example.aula22;

import com.example.aula24.Estoque;

public class CompraFacade {

    private Estoque estoque = new Estoque();
    private Cobranca cobranca = new Cobranca();
    private NotaFiscal notaFiscal = new NotaFiscal();
    private Entrega entrega = new Entrega();


    public void finalizarCompra() {
        estoque.darBaixa();
        cobranca.cobrar();
        notaFiscal.emitir();
        entrega.agendar();
    }

}
