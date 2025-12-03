package strategy;

import model.Pedido;

// Estratégia adicional de frete com desconto percentual.
public class FreteComDesconto implements EstrategiaDeFrete {
    private double valorFrete;
    private double percentualDesconto;

    public FreteComDesconto(double valorFrete, double percentualDesconto) {
        this.valorFrete = valorFrete;
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public double calcularValorFinal(Pedido pedido) {
        // Calcula o frete com desconto aplicado
        double freteComDesconto = valorFrete * (1 - percentualDesconto / 100);

        System.out.println("Frete com " + percentualDesconto + "% de desconto aplicado!");

        return pedido.getValorBruto() + freteComDesconto;
    }

}