package org.jonathan;

import org.jonathan.descontos.EstrategiaDesconto;

public class CalculadoraDeDesconto {

    public double aplicarDesconto(Pedido pedido, EstrategiaDesconto estrategiaDesconto) {
        double valor = pedido.getValorBruto();

        return estrategiaDesconto.calcularDesconto(valor);
    }

}
