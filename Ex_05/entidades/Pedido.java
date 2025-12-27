package entidades;

public class Pedido {
    private int numero;
    private double valor;

    // Construtor vazio
    public Pedido() {
    }

    public Pedido(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Pedido [número=" + numero + ", valor=R$ " + valor + "]";
    }
}