
public class Gerente extends Funcionario {
	private double bonusAnual;

	public Gerente(String nome, int matricula, double salarioBase, double bonusAnual) {
		super(nome, matricula, salarioBase);
		this.bonusAnual = bonusAnual;
	}

	@Override
	public double calcularSalario() {
		return salarioBase + (bonusAnual / 12);
	}

	
}
