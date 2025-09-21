package ingresso;

public class Evento {
	Ingresso i1;
	Ingresso i2;
	IngressoVIP i3;

	public Evento() {
		i1 = new Ingresso(100.0);
		i2 = new Ingresso(120.0);
		i3 = new IngressoVIP(150.0, 50.0);
	}

	public void venderIngresso1() {
		i1.vender();
	}

	public void venderIngresso2() {
		i2.vender();
	}

	public void venderIngressoVIP() {
		i3.vender();
	}

	public void mostrarIngressos() {
		System.out.println(i1);
		System.out.println(i2);
		System.out.println(i3);
	}

	public double calcularTotalVendido() {
		double total = 0;
		if (i1.isVendido())
			total += i1.valor;
		if (i2.isVendido())
			total += i2.valor;
		if (i3.isVendido())
			total += i3.valor + i3.valorAdicional;
		return total;
	}
}
