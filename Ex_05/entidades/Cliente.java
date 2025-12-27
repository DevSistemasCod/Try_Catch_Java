package entidades;

import java.util.ArrayList;

public class Cliente {
	private String nome;
	private int codigo;
	private String email;
	private ArrayList<Pedido> pedidos;

	public Cliente() {
		this.pedidos = new ArrayList<>();
	}

	public Cliente(String nome, int codigo, String email) {
		this.nome = nome;
		this.codigo = codigo;
		this.email = email;
		this.pedidos = new ArrayList<>();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public ArrayList<Pedido> getPedidos() {
		return pedidos;
	}

	public void adicionarPedido(Pedido p) {
		pedidos.add(p);
	}

	@Override
	public String toString() {
		return "Cliente [nome=" + nome + ", código=" + codigo + ", email=" + email + ", pedidos=" + pedidos + "]";
	}
}