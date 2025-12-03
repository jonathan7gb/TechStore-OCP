package org.jonathan.descontos;

public class Sazonal implements EstrategiaDesconto{

    @Override
    public double calcularDesconto(double valor) {
        return valor * 0.95;
    }
}
