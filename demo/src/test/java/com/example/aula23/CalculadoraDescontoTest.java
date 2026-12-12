package com.example.aula23;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.example.CalculadoraDesconto;

public class CalculadoraDescontoTest {

    @Test
    void deveRetornarValorSemDescontoParaClienteComum() {
        // Arrange - prepara
        CalculadoraDesconto calc = new CalculadoraDesconto();

        // Act - age
        double resultado = calc.aplicarDesconto(50.0, false);

        // Assert - confere
        assertEquals(50.0, resultado);
    }

    @Test
    void deveDar10PorcentoParaClienteVip() {
        // Arrange
        CalculadoraDesconto calc = new CalculadoraDesconto();

        // Act
        double resultado = calc.aplicarDesconto(200.0, true);

        // Assert
        assertEquals(180.0, resultado);
    }

    @Test
    void deveLancarExcecaoParaValorNegativo() {
        // Arrange
        CalculadoraDesconto calc = new CalculadoraDesconto();

        // Act + Assert juntos no assertThrows
        assertThrows(IllegalArgumentException.class, () -> calc.aplicarDesconto(-10.0, false));
    }
}



