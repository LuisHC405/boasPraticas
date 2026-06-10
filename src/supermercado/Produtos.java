package supermercado;

@Deprecated
public class Produtos extends Produto {
	public final String nome;
	public final double valor;
	public final int tipo;

	public Produtos(String nome, double valor, int tipo) {
		super(nome, valor, converterTipo(tipo));
		this.nome = nome;
		this.valor = valor;
		this.tipo = tipo;
	}

	private static TipoProduto converterTipo(int tipo) {
		return switch (tipo) {
		case 1 -> TipoProduto.ALIMENTO;
		case 2 -> TipoProduto.ELETRONICO;
		case 3 -> TipoProduto.MOVEL;
		default -> throw new IllegalArgumentException("Tipo de produto invalido: " + tipo);
		};
	}
}
