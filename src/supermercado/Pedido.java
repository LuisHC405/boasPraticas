package supermercado;

public class Pedido {
	private static final double VALOR_COMPRA_ALTA = 5000.0;

	private final Carrinho carrinho;
	private final String cliente;

	public Pedido(String nomeCliente) {
		this.cliente = nomeCliente;
		this.carrinho = new Carrinho();
	}

	public void fechar() {
		if (clienteInvalido()) {
			System.out.println("Erro: Sem cliente");
			return;
		}

		double total = carrinho.processar();

		if (total > VALOR_COMPRA_ALTA) {
			System.out.println("Aviso: Compra alta para " + cliente);
		}
	}

	public Carrinho getCarrinho() {
		return carrinho;
	}

	public String getCliente() {
		return cliente;
	}

	private boolean clienteInvalido() {
		return cliente == null || cliente.isBlank();
	}
}
