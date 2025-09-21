package controleRemoto;

public class Principal {

	public static void main(String[] args) {
		
		Televisao televisao = new Televisao();
		ControleRemoto controle = new ControleRemoto(televisao);
		
		controle.status();
		televisao.status();
		
		controle.avancarCanal();
		controle.status();
		televisao.status();
		
		controle.modificarCanal(10);
		controle.status();
		televisao.status();
		
		controle.retrocederCanal();
		controle.status();
		televisao.status();
	
	}

}
