package com.calculadoraimc.imc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculadoraIMCTest {

    @Test
    void masculinoAbaixoDoPeso() {
        double peso = 20.6;
        double altura = 1.0;
        String sexo = "masculino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Abaixo do peso", resultado);
    }

    @Test
    void masculinoNoPesoNormal() {
        double peso = 26.3;
        double altura = 1.0;
        String sexo = "masculino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("No peso normal", resultado);
    }

    @Test
    void masculinoMarginalmenteAcimaDoPeso() {
        double peso = 27.7;
        double altura = 1.0;
        String sexo = "masculino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Marginalmente acima do peso", resultado);
    }

    @Test
    void masculinoAcimaDoPesoIdeal() {
        double peso = 31.0;
        double altura = 1.0;
        String sexo = "masculino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Acima do peso ideal", resultado);
    }

    @Test
    void masculinoObeso() {
        double peso = 31.1;
        double altura = 1.0;
        String sexo = "masculino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Obeso", resultado);
    }

    @Test
    void femininoAbaixoDoPeso() {
        double peso = 19.0;
        double altura = 1.0;
        String sexo = "feminino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Abaixo do peso", resultado);
    }

    @Test
    void femininoNoPesoNormal() {
        double peso = 25.7;
        double altura = 1.0;
        String sexo = "feminino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("No peso normal", resultado);
    }



    @Test
    void femininoMarginalmenteAcimaDoPeso() {
        double peso = 27.2;
        double altura = 1.0;
        String sexo = "feminino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Marginalmente acima do peso", resultado);
    }

    @Test
    void femininoAcimaDoPesoIdeal() {
        double peso = 32.2;
        double altura = 1.0;
        String sexo = "feminino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Acima do peso ideal", resultado);
    }

    @Test
    void femininoObeso() {
        double peso = 32.3;
        double altura = 1.0;
        String sexo = "feminino";

        CalculadoraIMC calc = new CalculadoraIMC(peso, altura, sexo);
        String resultado = calc.calcularCondicao(peso, altura, sexo);

        Assertions.assertEquals("Obeso", resultado);
    }

    @Test
    void deveLancarExcecaoParaPesoInvalido() {
        try {
            new CalculadoraIMC(0.0, 1.75, "masculino");
            Assertions.fail("O peso inválido (zero) deveria ter causado uma exceção.");
        } catch (IllegalArgumentException e) {
            Assertions.assertEquals("Peso inválido: Deve ser maior do que zero", e.getMessage());
        }
    }

    @Test
    void deveLancarExcecaoParaAlturaInvalida() {
        try {
            new CalculadoraIMC(80.0, -1.0, "feminino");
            Assertions.fail("A altura inválida (negativa) deveria ter causado uma exceção.");
        } catch (IllegalArgumentException e) {
            Assertions.assertEquals("Altura inválida: Deve ser maior do que zero", e.getMessage());
        }
    }

    @Test
    void deveLancarExcecaoParaSexoInvalido() {
        try {
            new CalculadoraIMC(75.0, 1.80, "indefinido");
            Assertions.fail("O sexo inválido deveria ter causado uma exceção.");
        } catch (IllegalArgumentException e) {
            Assertions.assertEquals("Sexo inválido.", e.getMessage());
        }
    }
}
