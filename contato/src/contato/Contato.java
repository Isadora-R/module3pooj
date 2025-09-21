package contato;

public class Contato {
	public int codigo;
	public String nome;
	public String endereco;
	public String email;
	public String telefone;
	public String observacao;

	public Contato(int codigo) {

		this.codigo = validaCodigo(codigo);
		this.nome = "";
		this.endereco = "";
		this.email = "";
		this.telefone = "";
		this.observacao = "";

	}

	public Contato(int codigo, String nome) {

		this.codigo = validaCodigo(codigo);
		this.nome = nome;
		this.endereco = "";
		this.email = "";
		this.telefone = "";
		this.observacao = "";
	}

	public Contato(int codigo, String nome, String email) {
		this.codigo = validaCodigo(codigo);
		this.nome = nome;
		this.endereco = "";
		this.email = email;
		this.telefone = "";
		this.observacao = "";
	}

	public Contato(String telefone) {

		this.codigo = 0;
		this.nome = "";
		this.endereco = "";
		this.email = "";
		this.telefone = validaTelefone(telefone);
		this.observacao = "";

	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = validaCodigo(codigo);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getEmail() {
		return email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = validaTelefone(telefone);
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public void imprimirContato() {
		System.out.println("Código: " + codigo);
		System.out.println("Nome: " + nome);
		System.out.println("Endereço: " + endereco);
		System.out.println("E-mail: " + email);
		System.out.println("Telefone: " + telefone);
		System.out.println("Observação: " + observacao + "\n");
	}

	private int validaCodigo(int codigo) {
		if (codigo >= 1000 && codigo <= 9999) {
			return codigo;
		} else {
			System.out.println("Código inválido!");
			return 0;
		}
	}

	private String validaTelefone(String telefone) {
		if (telefone != null && telefone.length() == 8) {
			return telefone;
		} else {
			System.out.println("Telefone inválido!");
			return "";
		}
	}

	public Contato duplicar() {
		Contato copia = new Contato(this.codigo, this.nome, this.email);
		copia.setEndereco(this.endereco);
		copia.setTelefone(this.telefone);
		copia.setObservacao(this.observacao);
		return copia;
	}

	public boolean estaCompleto() {
		return codigo != 0 && !nome.isEmpty() && !endereco.isEmpty() && !email.isEmpty() && !telefone.isEmpty()
				&& !observacao.isEmpty();
	}

}
