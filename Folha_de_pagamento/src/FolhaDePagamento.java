public class FolhaDePagamento {
	
	public static void main(String[] args) {
		Funcionario funcionario = new Funcionario("Issamo", 01610010, 1500);
		Gerente gerente = new Gerente("Lavínia", 01610010, 5000, 500);
		Vendedor vendedor = new Vendedor("Issamo", 01610010, 1500, 15, 2);
		
		System.out.printf("Nome: %s Salario: %.2f\n", gerente.nome, gerente.calcularSalario());
		System.out.printf("Nome: %s Salario: %.2f\n", vendedor.nome, vendedor.calcularSalario());
		System.out.printf("Nome: %s Salario: %.2f\n", funcionario.nome, funcionario.calcularSalario());
	}
	
}
