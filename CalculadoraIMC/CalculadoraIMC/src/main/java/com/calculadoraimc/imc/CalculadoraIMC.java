package com.calculadoraimc.imc;

public class CalculadoraIMC {

    public String calcularCondicao(double peso, double altura, char sexo) {
        if (peso <= 0 || altura <= 0) {
            throw new IllegalArgumentException("Peso e altura devem ser valores positivos.");
        }

        double imc = peso / (altura * altura);

        return switch (Character.toUpperCase(sexo)) {
            case 'F' -> {
                if (imc < 19.1) yield "Abaixo do peso";
                if (imc < 25.8) yield "No peso normal";
                if (imc < 27.3) yield "Marginalmente acima do peso";
                if (imc < 32.3) yield "Acima do peso ideal";
                yield "Obeso";
            }
            case 'M' -> {
                if (imc < 20.7) yield "Abaixo do peso";
                if (imc < 26.4) yield "No peso normal";
                if (imc < 27.8) yield "Marginalmente acima do peso";
                if (imc < 31.1) yield "Acima do peso ideal";
                yield "Obeso";
            }
            default -> throw new IllegalArgumentException("Sexo inválido. Utilize 'M' ou 'F'.");
        };
    }
}