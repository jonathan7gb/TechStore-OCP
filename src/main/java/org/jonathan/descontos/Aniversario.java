package org.jonathan.descontos;

public class Aniversario implements EstrategiaDesconto{

    @Override
    public double calcularDesconto(double valor) {
        return valor * 0.80;
    }

}
