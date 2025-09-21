package produto;

public class Principal {
	
	public static void main(String[] args) {
		
		Produto prod1 = new Produto("Cabo USB", 50.00, 2);
        Produto prod2 = new Produto("Carregador de notebook", 150.00, 1);
        Produto prod3 = new Produto("Monitor", 800.00, 1);
        
        prod1.comprarProduto();
        prod2.comprarProduto();
        prod3.comprarProduto();
		
	}

}
