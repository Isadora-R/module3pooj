package faturaLoja;

public class Principal {

	public static void main(String[] args) {
		
		FaturaLoja fatura = new FaturaLoja(5, "Fone de Ouvido",2,15.99);
		
		System.out.println(fatura.getItem() + " - " + fatura.getDescricao());
        System.out.println("Quantidade: " + fatura.getQuantidade());
        System.out.println("Preço Unitário: R$ " + fatura.getPrecoUnitario());
        System.out.println("Total sem desconto: R$ " + fatura.getValorFatura());

       fatura.aplicarDesconto(0.20);

        System.out.println("\nPreço Unitário com desconto: R$ " + fatura.getPrecoUnitario());
        System.out.println("Total com desconto: R$ " + fatura.getValorFatura());
		

	}

}
