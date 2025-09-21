package ingresso;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Evento evento = new Evento();

        System.out.println("Ingressos disponíveis:");
        evento.mostrarIngressos();

        
        evento.venderIngresso1();
        evento.venderIngressoVIP();

        System.out.println("\nDepois da venda:");
        evento.mostrarIngressos();
 
        System.out.println("\nTotal vendido: R$ " + evento.calcularTotalVendido());
    }
}
