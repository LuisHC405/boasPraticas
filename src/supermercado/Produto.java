package supermercado;

public class Produto {
	private final String nome;
	private final double valor;
	private final TipoProduto tipo;

	public Produto(String nome, double valor, TipoProduto tipo) {
		this.nome = nome;
		this.valor = valor;
		this.tipo = tipo;
	}

	public String getNome() {
		return nome;
	}

	public double getValor() {
		return valor;
	}

	public TipoProduto getTipo() {
		return tipo;
	}

	public double getValorComImposto() {
		return valor + tipo.calcularImposto(valor);
	}
}
