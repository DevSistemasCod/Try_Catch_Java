package principal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PrincipalExerc02 {
	public static void main(String[] args) {
		boolean permanecerNoLaco = true;
		int valor = 0, contador = 0, tamanhoVetor = 0;
		int[] vetor = new int[5];

		Scanner lerDados = new Scanner(System.in);
		int i = 0;
		do {
			try {
				System.out.println("Informe o tamanho do vetor: ");
				tamanhoVetor = lerDados.nextInt();
				for (i = contador; i < tamanhoVetor; i++) {
					System.out.print("Informe o valor para a posição " + i + ": ");
					valor = lerDados.nextInt();
					contador = i;
					vetor[i] = valor;
				}
				permanecerNoLaco = false;
			} catch (ArrayIndexOutOfBoundsException e) {
				System.err.println("\nPosição inexistente. O vetor possui apenas 5 posições. \n" + e.getMessage());
				break;
			} catch (InputMismatchException e) {
				System.err.println("Valor informado não é um número válido. " + e.getMessage());
				lerDados.nextLine();
			}
		} while (permanecerNoLaco);

		lerDados.close();
		System.out.println("Valores do vetor:");
		for (int j = 0; j < vetor.length ; j++) {
			System.out.println("Posição " + j + ": " + vetor[j]);
		}
	}
}
