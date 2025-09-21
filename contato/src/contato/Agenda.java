package contato;

import java.util.ArrayList;
import java.util.List;

public class Agenda {

	public List<Contato> contatos;
	public String nomeAgenda;
	public String descricao;

	public Agenda(String nomeAgenda, String descricao) {
		this.nomeAgenda = nomeAgenda;
		this.descricao = descricao;
		this.contatos = new ArrayList<>();
	}

	public void adicionarContato(Contato contato) {
		contatos.add(contato);
	}

	public void listarContatos() {
		System.out.println("Agenda: " + nomeAgenda);
		System.out.println("Descrição: " + descricao + "\n");
		for (Contato c : contatos) {
			c.imprimirContato();
		}
	}

}
