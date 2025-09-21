package empregadosFirma;

public class Empregado {
	
	public String primeiroNome;
	public String sobrenome;
	public double salarioMensal;
	
	public Empregado(String primeiroNome, String sobrenome, double salarioMensal) {
		
		this.primeiroNome = primeiroNome;
		this.sobrenome = sobrenome;
		setSalarioMensal(salarioMensal);
		
	}
	
	public void setPrimeiroNome(String primeiroNome) {
		this.primeiroNome = primeiroNome;
	}
	
	public String getPrimeiroNome() {
		return primeiroNome;
	}
	
	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}
	
	public String getSobrenome() {
		return sobrenome;
	}
	
	public void setSalarioMensal(double salarioMensal) {
		if(salarioMensal > 0) {
			this.salarioMensal = salarioMensal;
		}
		else {
			this.salarioMensal = 0.0;
		}
	}
	
	public double salarioAnual() {
		return salarioMensal*12;
	}
	
	public void darAumento(double aumento) {
		this.salarioMensal += this.salarioMensal*(aumento/100);
	}
	
	

}
