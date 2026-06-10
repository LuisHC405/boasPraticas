package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import supermercado.Produto;
import supermercado.TipoProduto;

public class ProdutoTest {

	@Test
	public void deveCriarProdutoComAtributosCorretos() {
		String nome = "Arroz";
		double valor = 10.0;
		TipoProduto tipoAlimento = TipoProduto.ALIMENTO;

		Produto produto = new Produto(nome, valor, tipoAlimento);

		assertEquals("Arroz", produto.getNome(), "O nome do produto deveria estar correto");
		assertEquals(10.0, produto.getValor(), 0.001, "O valor do produto deveria estar correto");
		assertEquals(TipoProduto.ALIMENTO, produto.getTipo(), "O tipo do produto deveria ser alimento");
	}
}
