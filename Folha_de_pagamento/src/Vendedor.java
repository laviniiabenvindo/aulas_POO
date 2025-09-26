
public class Vendedor extends Funcionario {
	private double comissaoPorVendas;
	private int totalVendas;
	
	public Vendedor(String nome, int matricula, double salarioBase, double comissaoPorVendas, int totalVendas) {
		super(nome, matricula, salarioBase);
		this.comissaoPorVendas = comissaoPorVendas;
		this.totalVendas = totalVendas;
	}

	@Override
	public double calcularSalario() {
		return salarioBase + (comissaoPorVendas * totalVendas) ;
	}

	
}
