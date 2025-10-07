package com.calculadoraimc.imc;

public class CalculadoraIMC {

    private double peso;
    private double altura;
    private String sexo;

    public CalculadoraIMC(double peso, double altura, String sexo) {
        setPeso(peso);
        setAltura(altura);
        setSexo(sexo);
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("Peso inválido: Deve ser maior do que zero");
        }
        this.peso = peso;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            throw new IllegalArgumentException("Altura inválida: Deve ser maior do que zero");
        }
        this.altura = altura;
    }

    public void setSexo(String sexo) {
        if (sexo.equalsIgnoreCase("MASCULINO")) {
            this.sexo = "masculino";
        }
        else if (sexo.equalsIgnoreCase("FEMININO")) {
            this.sexo = "feminino";
        }
        else {
            throw new IllegalArgumentException("Sexo inválido.");
        }
    }

    public String calcularCondicao(double peso, double altura, String sexo) {

        double imc = peso / (altura * altura);

        if (sexo.equalsIgnoreCase("masculino")) {
            if (imc < 20.7) {
                return "Abaixo do peso";
            }
            if (imc < 26.4) {
                return "No peso normal";
            }
            if (imc < 27.8) {
                return "Marginalmente acima do peso";
            }
            if (imc < 31.1) {
                return "Acima do peso ideal";
            }
        } else if (sexo.equalsIgnoreCase("feminino")) {
            if (imc < 19.1) {
                return "Abaixo do peso";
            }
            if (imc < 25.8) {
                return "No peso normal";
            }
            if (imc < 27.3) {
                return "Marginalmente acima do peso";
            }
            if (imc < 32.3) {
                return "Acima do peso ideal";
            }
        }
        return "Obeso";
    }
}
