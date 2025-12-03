package strategy;

import model.Pedido;

// Estratégia de frete padrão que adiciona um valor fixo ao pedido.
public class FretePadrao implements EstrategiaDeFrete {
    private double valorFrete;

    public FretePadrao(double valorFrete) {
        // Validação de pré-condição: frete não pode ser negativo
        if (valorFrete < 0) {
            throw new IllegalArgumentException("Frete não pode ser negativo.");
        }

        this.valorFrete = valorFrete;
    }

    @Override
    public double calcularValorFinal(Pedido pedido) {
        // Implementação simples: valor bruto + frete fixo
        // GARANTE: valorFinal >= valorBruto
        return pedido.getValorBruto() + valorFrete;
    }

    public double getValorFrete() {
        return valorFrete;
    }

}