package contato;

public class Cliente {
	public String nome;
	public Agenda agenda;

	public Cliente(String nome, Agenda agenda) {
		this.nome = nome;
		this.agenda = agenda;
	}

	public void mostrarAgenda() {
		System.out.println("Cliente: " + nome);
		agenda.listarContatos();
	}
}
