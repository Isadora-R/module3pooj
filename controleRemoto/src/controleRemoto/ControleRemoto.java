package controleRemoto;

public class ControleRemoto {

	public int canal;
	public int volume;
	public boolean tvLigada;
	public Televisao tv;
	
	public ControleRemoto(Televisao tv) {
		this.tv= tv;
		tvLigada=true;
	}
	
	public void avancarCanal() {
		canal++;
		tv.canal = canal;
	}
	
	public void retrocederCanal() {
		canal--;
		tv.canal = canal;
	}
	
	public void modificarCanal(int canal) {
		this.canal = canal;
		tv.canal = canal;
	}
	
	public void ligarTV() {
		tvLigada = true;
	}
	
	public void desligarTV(){
		tvLigada = false;
	}
	
	public void status() {
		System.out.println("Controle - Canal " + canal + " Volume: " + volume);
	}
	

}
