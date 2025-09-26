
public class Funcionario {

	String nome;
	private int matricula;
	protected double salarioBase;
	
	public Funcionario(String nome, int matricula, double salarioBase) {
		super();
		this.nome = nome;
		this.matricula = matricula;
		this.salarioBase = salarioBase;
	}
	
	public double calcularSalario() {
		return salarioBase;
	}
}
