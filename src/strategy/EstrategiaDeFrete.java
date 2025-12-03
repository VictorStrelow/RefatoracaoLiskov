package strategy;

import model.Pedido;

// Interface que define o contrato para diferentes estratégias de cálculo de frete.
public interface EstrategiaDeFrete {

    // Calcula o valor final do pedido aplicando a lógica de frete específica.
    double calcularValorFinal(Pedido pedido);

}