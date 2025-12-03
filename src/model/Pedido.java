package model;

// Classe de entidade Pedido - SIMPLIFICADA e COESA.
public class Pedido {
    private double valorBruto;

    public Pedido(double valorBruto) {
        // Validação de invariante: valor não pode ser negativo
        if (valorBruto < 0) {
            throw new IllegalArgumentException("Valor bruto não pode ser negativo.");
        }
        this.valorBruto = valorBruto;
    }

    public double getValorBruto() {
        return valorBruto;
    }

}