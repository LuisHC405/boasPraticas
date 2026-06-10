package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import supermercado.Pedido;
import supermercado.Produto;
import supermercado.TipoProduto;

public class PedidoTest {

	@Test
	public void deveFecharCarrinhoAoFecharPedido() {
		Pedido pedido = new Pedido("Maria");
		pedido.getCarrinho().add(new Produto("Livro", 50.0, TipoProduto.MOVEL));

		pedido.fechar();

		assertEquals("fechado", pedido.getCarrinho().getStatus(),
				"O carrinho deveria estar com status fechado apos fechar o pedido");
	}

	@Test
	public void naoDeveProcessarPedidoSemCliente() {
		Pedido pedido = new Pedido("");
		pedido.getCarrinho().add(new Produto("Item", 100.0, TipoProduto.ALIMENTO));

		pedido.fechar();

		assertEquals("aberto", pedido.getCarrinho().getStatus(),
				"O carrinho NAO deveria ser fechado se nao houver cliente");
	}
}
