package principal;

import java.util.Scanner;

import entidades.Estudante;

public class PrincipalExerc07 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Digite a idade do aluno: ");
        int idade = sc.nextInt();
        sc.nextLine(); // limpar buffer

        System.out.print("Digite o curso do aluno: ");
        String curso = sc.nextLine();

        try {
            Estudante aluno = new Estudante(nome, idade, curso);
            System.out.println("\nAluno cadastrado com sucesso!");
            System.out.println(aluno);

        } catch (NullPointerException e) {
            System.out.println("\nErro ao criar aluno: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("\nErro ao criar aluno: " + e.getMessage());
        }
    }
		
}