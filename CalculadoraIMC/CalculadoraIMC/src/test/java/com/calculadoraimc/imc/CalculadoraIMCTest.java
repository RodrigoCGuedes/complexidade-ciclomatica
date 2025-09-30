package com.calculadoraimc.imc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraIMCTest {

    private CalculadoraIMC calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraIMC();
    }

    private double alturaParaIMC(double peso, double imc) {
        return Math.sqrt(peso / imc);
    }

    @Test
    @DisplayName("Mulher com IMC = 19.1 deve estar No peso normal")
    void testeMulherPesoNormalLimiteInferior() {
        double peso = 60;
        double altura = alturaParaIMC(peso, 19.1);
        assertEquals("No peso normal", calculadora.calcularCondicao(peso, altura, 'f'));
    }

    @Test
    @DisplayName("Homem com IMC = 20.7 deve estar No peso normal")
    void testeHomemPesoNormalLimiteInferior() {
        double peso = 70;
        double altura = alturaParaIMC(peso, 20.7);
        assertEquals("No peso normal", calculadora.calcularCondicao(peso, altura, 'm'));
    }

    @Test
    @DisplayName("Homem obeso no limite")
    void testeHomemObesoLimite() {
        double peso = 80;
        double altura = alturaParaIMC(peso, 31.1);
        assertEquals("Obeso", calculadora.calcularCondicao(peso, altura, 'M'));
    }

    @Test
    @DisplayName("Deve lançar exceção para sexo inválido")
    void testeSexoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcularCondicao(70, 1.75, 'X'));
    }

    @Test
    @DisplayName("Deve lançar exceção para altura inválida")
    void testeAlturaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcularCondicao(70, 0, 'M'));
    }
}
