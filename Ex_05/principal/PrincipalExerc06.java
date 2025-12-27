package principal;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import entidades.Pedido;
import entidades.Cliente;

public class PrincipalExerc06 {

	public static void main(String[] args) {

		Scanner lerTeclado = new Scanner(System.in);
		ArrayList<Cliente> clientes = new ArrayList<>();
		int opcao = 0;

		do {
			try {
				System.out.println("\n=== MENU LOJA VIRTUAL ===");
				System.out.println("1 - Cadastrar cliente");
				System.out.println("2 - Registrar pedido");
				System.out.println("3 - Listar clientes e pedidos");
				System.out.println("0 - Sair");
				System.out.print("Escolha uma opção: ");
				opcao = lerTeclado.nextInt();
				lerTeclado.nextLine(); // limpar buffer

				switch (opcao) {

					case 1:
						System.out.print("Nome do cliente: ");
						String nome = lerTeclado.nextLine();

						System.out.print("Código: ");
						int codigo = lerTeclado.nextInt();
						lerTeclado.nextLine();

						System.out.print("Email: ");
						String email = lerTeclado.nextLine();

						Cliente cliente = new Cliente(nome, codigo, email);
						clientes.add(cliente);
						System.out.println("Cliente cadastrado com sucesso!");
						break;

					case 2:
						if (clientes.isEmpty()) {
							System.out.println("Nenhum cliente cadastrado ainda!");
							break;
						}

						System.out.print("Informe o código do cliente para o pedido: ");
						int codigoCliente = lerTeclado.nextInt();

						Cliente clienteEncontrado = null;
						for (Cliente c : clientes) {
							if (c.getCodigo() == codigoCliente) {
								clienteEncontrado = c;
								break;
							}
						}

						if (clienteEncontrado == null) {
							System.out.println("Cliente não encontrado!");
							break;
						}

						System.out.print("Número do pedido: ");
						int numero = lerTeclado.nextInt();

						System.out.print("Valor do pedido: ");
						double valor = lerTeclado.nextDouble();

						Pedido p = new Pedido(numero, valor);
						clienteEncontrado.adicionarPedido(p);
						System.out.println("Pedido registrado com sucesso!");
						break;

					case 3:
						if (clientes.isEmpty()) {
							System.out.println("Nenhum cliente cadastrado.");
						} else {
							System.out.println("\n=== LISTA DE CLIENTES ===");
							for (Cliente cli : clientes) {
								System.out.println(cli);
							}
						}
						break;

					case 0:
						System.out.println("Encerrando o programa...");
						break;

					default:
						System.out.println("Opção inválida!");
						break;
				}

			} catch (InputMismatchException e) {
				System.err.println("Erro: tipo de dado incorreto! Digite novamente.");
				lerTeclado.nextLine(); // limpa buffer
			} catch (Exception e) {
				System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
			}

		} while (opcao != 0);

		lerTeclado.close();
	}
}
