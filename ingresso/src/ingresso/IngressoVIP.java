package ingresso;

public class IngressoVIP extends Ingresso {
	public double valorAdicional;

	public IngressoVIP(double valor, double valorAdicional) {
		super(valor);
		this.valorAdicional = valorAdicional;
	}

	public String toString() {
		return "Ingresso VIP - Valor: R$ " + (valor + valorAdicional) + (vendido ? " (Vendido)" : " (Disponível)");
	}
}
