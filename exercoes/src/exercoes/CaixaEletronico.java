package exercoes;

public class CaixaEletronico {

	public static void main(String[] args) throws SaldoInsuficienteException {
		ContaBancaria conta = new ContaBancaria(500);
		
		try {
			conta.sacar(5011);
		} catch (SaldoInsuficienteException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Operação finalizada");
		}
	}

}
