package principal;
import java.util.Scanner;

public class PrincipalExerc09 {

  public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();

        System.out.print("Preço do produto: ");
        double preco = sc.nextDouble();

        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();

        try {
            Produto p = new Produto(nome, preco, quantidade);
            System.out.println("\nProduto cadastrado com sucesso!");
            System.out.println(p);

        } catch (PrecoInvalidoException e) {
            System.out.println("\nErro: " + e.getMessage());
        } catch (NullPointerException | RuntimeException e) {
            System.out.println("\nErro: " + e.getMessage());
        }
    }
}
