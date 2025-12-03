package strategy;

import model.Pedido;

// Estratégia de frete grátis promocional.
public class FreteGratis implements EstrategiaDeFrete {

    @Override
    public double calcularValorFinal(Pedido pedido) {
        System.out.println("Frete grátis aplicado!");
        // Retorna o valor bruto sem adicionar frete
        return pedido.getValorBruto();
    }

}