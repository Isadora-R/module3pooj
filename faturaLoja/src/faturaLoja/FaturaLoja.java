package faturaLoja;

public class FaturaLoja {

	public int item;
	public String descricao;
	public int quantidade;
	public double precoUnitario;

	public FaturaLoja(int item, String descricao, int quantidade, double precoUnitario) {
		this.item = item;
		this.descricao = descricao;
		setQuantidade(quantidade);
		setPrecoUnitario(precoUnitario);
	}

	public int getItem() {
		return item;
	}

	public void setItem(int item) {
		this.item = item;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getPrecoUnitario() {
		return precoUnitario;
	}

	public void setPrecoUnitario(double precoUnitario) {
		if (precoUnitario > 0) {
			this.precoUnitario = precoUnitario;
		} else {
			this.precoUnitario = 0.0;
		}
	}

	public double getValorFatura() {
		return quantidade * precoUnitario;
	}

	public void aplicarDesconto(double desc) {
		if (desc > 0 && desc <= 1) {
			precoUnitario = precoUnitario - (precoUnitario * desc);
		}
	}
}
