package com.calculadoraimc.imc;

public class CalculadoraIMC {

    public String calcularCondicao(double peso, double altura, char sexo) {

        double imc = peso / (altura * altura);

        return switch (Character.toUpperCase(sexo)) { // 1
            case 'F' -> { // 2
                if (imc < 19.1) yield "Abaixo do peso"; // 5
                if (imc < 25.8) yield "No peso normal"; // 6
                if (imc < 27.3) yield "Marginalmente acima do peso"; // 7
                if (imc < 32.3) yield "Acima do peso ideal"; // 8
                yield "Obeso"; // 9
            }
            case 'M' -> { // 3
                if (imc < 20.7) yield "Abaixo do peso"; // 10
                if (imc < 26.4) yield "No peso normal"; // 11
                if (imc < 27.8) yield "Marginalmente acima do peso"; // 12
                if (imc < 31.1) yield "Acima do peso ideal"; // 13
                yield "Obeso"; // 14
            }
            default -> throw new IllegalArgumentException("Sexo inválido. Utilize 'M' ou 'F'."); // 4
        };
    }
}
