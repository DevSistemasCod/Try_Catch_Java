package principal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PrincipalExerc01 {
	public static void metodo1() {
		System.out.println("Início da metodo1.");
		int[] vetor = new int[5];

		try {
			for (int i = 0; i < 10; i++) {
				vetor[i] = i; // vai gerar ArrayIndexOutOfBoundsException quando i >= 5
				System.out.println(i);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println("Erro: Tentativa de acessar posição inválida do vetor!");
		}

		System.out.println("Fim da metodo1."); // continua a execução
	}

	public static void main(String[] args) {
		System.out.println("Início da main.");
		metodo1();
		System.out.println("Fim da main.");
	}
}
