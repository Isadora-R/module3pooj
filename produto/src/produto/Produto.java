package produto;

public class Produto {

	public String nome;
	public double preco;
	public int quantidade;
	public boolean comprado;

	public Produto(String nome, double preco, int quantidade) {
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
		this.comprado = false;
	}

	public String getNome() {
		return nome;
	}

	public double getPreco() {
		return preco;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public boolean getComprado() {
		return comprado;
	}

	public double calculaDesconto(double preco) {
		if (preco <= 100) {
			return 0.0;
		} else if (preco < 200) {
			return 0.10;
		} else if (preco <= 500) {
			return 0.20;
		} else {
			return 0.25;
		}
	}
	
	public void comprarProduto() {
		this.comprado = true;
		
		double valorProduto = preco * quantidade;
		double desconto = calculaDesconto(preco);
		double total = valorProduto - (valorProduto * desconto);
		
		System.out.println("Produto: " + nome);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitário: R$ " + preco);
        System.out.println("Valor ttotal com desconto: R$ " + total);
	}

}
