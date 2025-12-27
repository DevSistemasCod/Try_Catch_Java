package principal;
import java.util.Scanner;

public class PrincipalExerc08 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do titular: ");
        String nome = sc.nextLine();

        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();

        ContaBancaria conta = new ContaBancaria(nome, saldo);

        System.out.print("Valor para saque: ");
        double valorSaque = sc.nextDouble();

        try {
            conta.sacar(valorSaque);
            System.out.println("\nSaque realizado com sucesso!");
        } catch (SaldoInsuficienteException e) {
            System.out.println("\nErro: " + e.getMessage());
        }

        System.out.println(conta);
    }
}
