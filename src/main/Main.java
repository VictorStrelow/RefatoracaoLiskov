package main;

import model.Pedido;
import service.ProcessadorDePagamento;
import strategy.EstrategiaDeFrete;
import strategy.FretePadrao;
import strategy.FreteGratis;

// Classe principal que demonstra o uso do padrão Strategy respeitando o Princípio de Substituição de Liskov.
public class Main {
    public static void main(String[] args) {
        // Instancia o processador uma única vez
        ProcessadorDePagamento processador = new ProcessadorDePagamento();

        // CENÁRIO 1: Pedido com frete padrão
        System.out.println("=== PEDIDO COM FRETE PADRÃO ===");
        Pedido pedido1 = new Pedido(100.0);
        EstrategiaDeFrete fretePadrao = new FretePadrao(15.0);
        // LSP: FretePadrao pode ser usado onde EstrategiaDeFrete é esperada
        processador.processar(pedido1, fretePadrao);

        // CENÁRIO 2: Pedido com frete grátis (Promoção)
        System.out.println("=== PEDIDO COM FRETE GRÁTIS ===");
        Pedido pedido2 = new Pedido(200.0);
        EstrategiaDeFrete freteGratis = new FreteGratis();
        // LSP: FreteGratis pode substituir FretePadrao sem quebrar o processador
        // DIFERENTE DO CÓDIGO VIOLADOR: Não quebra expectativas do cliente
        processador.processar(pedido2, freteGratis);

        // CENÁRIO 3: Pedido com frete expresso (mesmo tipo, valor diferente)
        System.out.println("=== PEDIDO COM FRETE EXPRESSO ===");
        Pedido pedido3 = new Pedido(150.0);
        EstrategiaDeFrete freteExpresso = new FretePadrao(30.0);
        // LSP: Outra instância de FretePadrao, funciona perfeitamente
        processador.processar(pedido3, freteExpresso);

    }

}