package contato;

public class Principal {

	public static void main(String[] args) {

		Contato c1 = new Contato(1234, "Maria da Silva", "maria.silva@email.com");
		c1.setEndereco("Rua A, 123");
		c1.setTelefone("12345678");
		c1.setObservacao("Unifei");

		Contato c2 = new Contato(5678, "João");
		c2.setEndereco("Rua B, 456");
		c2.setTelefone("87654321");
		c2.setObservacao("Vizinho");

		Contato c3 = c1.duplicar();
		c3.setNome("Maria 2");

		Agenda agenda = new Agenda("Agenda123", "agenda do celular");
		agenda.adicionarContato(c1);
		agenda.adicionarContato(c2);
		agenda.adicionarContato(c3);

		Cliente cliente = new Cliente("Isadora", agenda);

		cliente.mostrarAgenda();
	}
}
