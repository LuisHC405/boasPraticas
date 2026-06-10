package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import supermercado.Carrinho;
import supermercado.Produto;
import supermercado.TipoProduto;

public class CarrinhoTest {

	@Test
	public void deveCalcularImpostoParaAlimentos() {
		Carrinho carrinho = new Carrinho();
		carrinho.add(new Produto("Feijao", 100.0, TipoProduto.ALIMENTO));

		double total = carrinho.processar();

		assertEquals(105.0, total, 0.001);
	}

	@Test
	public void deveCalcularImpostoParaEletronicos() {
		Carrinho carrinho = new Carrinho();
		carrinho.add(new Produto("Fone", 100.0, TipoProduto.ELETRONICO));

		double total = carrinho.processar();

		assertEquals(120.0, total, 0.001);
	}

	@Test
	public void deveCalcularImpostoParaMoveis() {
		Carrinho carrinho = new Carrinho();
		carrinho.add(new Produto("Cadeira", 100.0, TipoProduto.MOVEL));

		double total = carrinho.processar();

		assertEquals(110.0, total, 0.001);
	}

	@Test
	public void deveAplicarDescontoParaComprasAcimaDeMilReais() {
		Carrinho carrinho = new Carrinho();
		carrinho.add(new Produto("TV", 1000.0, TipoProduto.ELETRONICO));

		double total = carrinho.processar();

		assertEquals(1080.0, total, 0.001);
	}

	@Test
	public void naoDeveAdicionarProdutoSeCarrinhoEstiverFechado() {
		Carrinho carrinho = new Carrinho();
		carrinho.add(new Produto("Item 1", 10.0, TipoProduto.ALIMENTO));

		carrinho.processar();
		carrinho.add(new Produto("Item 2", 10.0, TipoProduto.ALIMENTO));

		assertEquals(1, carrinho.getProdutos().size(), "Nao deveria ser possivel adicionar itens em um carrinho fechado");
	}

	@Test
	public void deveRetornarZeroParaCarrinhoVazio() {
		Carrinho carrinho = new Carrinho();

		double total = carrinho.processar();

		assertEquals(0.0, total, 0.001);
	}
}
