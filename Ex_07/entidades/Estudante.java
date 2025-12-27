package entidades;

public class Estudante {

    private String nome;
    private int idade;
    private String curso;

    public Estudante(String nome, int idade, String curso) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new NullPointerException("Nome não pode ser vazio!");
        }

        if (idade < 0) {
            throw new RuntimeException("Idade não pode ser negativa!");
        }

        if (curso == null || curso.trim().isEmpty()) {
            throw new NullPointerException("Curso não pode ser vazio!");
        }

        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + ", Idade: " + idade + ", Curso: " + curso;
    }
}
