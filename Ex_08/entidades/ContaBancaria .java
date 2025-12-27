public class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente! Saldo atual: " + saldo
            );
        }
        saldo = saldo - valor;
    }

    @Override
    public String toString() {
        return "Titular: " + titular + " - Saldo: " + saldo;
    }
}