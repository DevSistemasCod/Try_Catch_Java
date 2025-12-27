public class Produto {

    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) throws PrecoInvalidoException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new NullPointerException("Nome do produto não pode ser vazio!");
        }

        if (preco <= 0) {
            throw new PrecoInvalidoException("Preço deve ser maior que zero.");
        }

        if (quantidade < 0) {
            throw new RuntimeException("Quantidade não pode ser negativa.");
        }

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return nome + " | Preço: R$" + preco + " | Qtd: " + quantidade;
    }
}
