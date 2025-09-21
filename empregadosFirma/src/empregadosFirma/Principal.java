package empregadosFirma;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Empregado funcionarioUm = new Empregado("Janet", "Janets", 1234.56);
		Empregado funcionarioDois = new Empregado("Joanne", "Trattoria", 789.10);

		System.out.println("Nome do funcionário(a): " + funcionarioUm.getPrimeiroNome() + " "
				+ funcionarioUm.getSobrenome() + " | " + "Salário anual: R$ " + funcionarioUm.salarioAnual());

		System.out.println("Nome do funcionário(a): " + funcionarioDois.getPrimeiroNome() + " "
				+ funcionarioDois.getSobrenome() + " | " + "Salário anual: R$ " + funcionarioDois.salarioAnual());

		funcionarioUm.darAumento(-15);
		funcionarioDois.darAumento(50);

		System.out.println("\nNome do funcionário(a): " + funcionarioUm.getPrimeiroNome() + " "
				+ funcionarioUm.getSobrenome() + " | " + "Salário anual: R$ " + funcionarioUm.salarioAnual());

		System.out.println("Nome do funcionário(a): " + funcionarioDois.getPrimeiroNome() + " "
				+ funcionarioDois.getSobrenome() + " | " + "Salário anual: R$ " + funcionarioDois.salarioAnual());

	}

}
