package org.jonathan;

import org.jonathan.descontos.Aniversario;
import org.jonathan.descontos.Cupom;
import org.jonathan.descontos.Sazonal;
import org.jonathan.descontos.VIP;

import javax.sound.midi.spi.SoundbankReader;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        CalculadoraDeDesconto calculadoraDeDesconto = new CalculadoraDeDesconto();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("""
                    || === CALCULADORA DE DESCONTO === ||
                    || INSIRA O VALOR DA COMPRA (R$):  """);
            double valor = sc.nextDouble();

            if(valor <= 0){
                throw new IllegalArgumentException("O valor não pode ser negativo!");
            }

            System.out.print("""
                    \n|| ==== SELECIONE O TIPO DE DESCONTO ==== ||
                    || 1 - SAZONAL (5%)
                    || 2 - CUPOM (10%)
                    || 3 - VIP (15%)
                    || 4 - ANIVERSÁRIO (20%)
                    || ESCOLHA: """);
            int escolhaDesconto = sc.nextInt();

            if(escolhaDesconto > 4 || escolhaDesconto < 1){
                throw new IllegalArgumentException("Escolha inválida!");
            }

            Pedido pedido = new Pedido("321321", valor, 10, "email@email.com");
            double valorFinal = 0;
            switch (escolhaDesconto){
                case 1 -> {
                    pedido.setTipoDesconto(TipoDesconto.SAZONAL);
                    Sazonal desconto = new Sazonal();
                    valorFinal = calculadoraDeDesconto.aplicarDesconto(pedido,  desconto);
                }
                case 2 -> {
                    pedido.setTipoDesconto(TipoDesconto.CUPOM);
                    Cupom desconto = new Cupom();
                    valorFinal = calculadoraDeDesconto.aplicarDesconto(pedido,  desconto);
                }
                case 3 -> {
                    pedido.setTipoDesconto(TipoDesconto.VIP);
                    VIP desconto = new VIP();
                    valorFinal = calculadoraDeDesconto.aplicarDesconto(pedido,  desconto);
                }
                case 4 -> {
                    pedido.setTipoDesconto(TipoDesconto.ANIVERSARIO);
                    Aniversario desconto = new Aniversario();
                    valorFinal = calculadoraDeDesconto.aplicarDesconto(pedido, desconto);
                }
            }

            System.out.println("\n|| ===================================== ||");
            System.out.println("|| Valor Final com desconto: R$" + valorFinal);
            System.out.println("|| ===================================== ||\n");
        }
    }
}