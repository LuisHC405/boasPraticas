package supermercado;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrinho {
	private static final String STATUS_ABERTO = "aberto";
	private static final String STATUS_FECHADO = "fechado";
	private static final double VALOR_MINIMO_PARA_DESCONTO = 1000.0;
	private static final double FATOR_DESCONTO = 0.90;

	private final List<Produto> produtos = new ArrayList<>();
	private String status = STATUS_ABERTO;

	public void add(Produto produto) {
		if (estaAberto()) {
			produtos.add(produto);
		}
	}

	public double processar() {
		double total = calcularTotal();
		String nota = montarNotaFiscal();

		total = aplicarDesconto(total);
		emitirNotaFiscal(nota, total);
		fechar();

		return total;
	}

	public List<Produto> getProdutos() {
		return Collections.unmodifiableList(produtos);
	}

	public String getStatus() {
		return status;
	}

	private boolean estaAberto() {
		return STATUS_ABERTO.equals(status);
	}

	private double calcularTotal() {
		double total = 0;

		for (Produto produto : produtos) {
			total += produto.getValorComImposto();
		}

		return total;
	}

	private String montarNotaFiscal() {
		StringBuilder nota = new StringBuilder();

		for (Produto produto : produtos) {
			nota.append(produto.getNome())
					.append(" : ")
					.append(produto.getValorComImposto())
					.append("\n");
		}

		return nota.toString();
	}

	private double aplicarDesconto(double total) {
		if (total > VALOR_MINIMO_PARA_DESCONTO) {
			return total * FATOR_DESCONTO;
		}

		return total;
	}

	private void emitirNotaFiscal(String nota, double total) {
		System.out.println("---- NOTA FISCAL ----");
		System.out.println(nota);
		System.out.println("TOTAL: " + total);
	}

	private void fechar() {
		status = STATUS_FECHADO;
	}
}
