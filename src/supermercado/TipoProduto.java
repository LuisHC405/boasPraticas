package supermercado;

public enum TipoProduto {
	ALIMENTO(0.05),
	ELETRONICO(0.20),
	MOVEL(0.10);

	private final double aliquotaImposto;

	TipoProduto(double aliquotaImposto) {
		this.aliquotaImposto = aliquotaImposto;
	}

	public double calcularImposto(double valor) {
		return valor * aliquotaImposto;
	}
}
