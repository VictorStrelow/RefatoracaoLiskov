package service;

import model.Pedido;
import strategy.EstrategiaDeFrete;

// Classe cliente que processa pagamentos de pedidos.
public class ProcessadorDePagamento {

    // Processa o pagamento do pedido aplicando a estratégia de frete fornecida.
    public double processar(Pedido pedido, EstrategiaDeFrete estrategiaFrete) {

        double valorFinal = estrategiaFrete.calcularValorFinal(pedido);

        // Validação pós-condição: valor final deve ser válido
        if (valorFinal < 0) {
            throw new IllegalStateException(
                    "Erro: Valor final não pode ser negativo."
            );
        }

        // Exibe informações do processamento
        System.out.println("Valor bruto: R$ " + pedido.getValorBruto());
        System.out.println("Valor final: R$ " + valorFinal);
        System.out.println("Pagamento processado com sucesso!\n");

        return valorFinal;
    }

}