package ingresso;

public class Ingresso {

	public double valor;
	public boolean vendido;
	
	public Ingresso(double valor) {
		this.valor = valor;
		this.vendido = false;
	}
	
	public boolean isVendido() {
        return vendido;
    }
	
	public void vender() {
		vendido = true;
	}
	
	public String toString() {
		return "Valor: R$ " + valor + (vendido ? " (Vendido)" : " (Disponível)");
	}

}
