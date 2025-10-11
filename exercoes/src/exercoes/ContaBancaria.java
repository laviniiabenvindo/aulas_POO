package exercoes;

public class ContaBancaria {
	private double saldo;

	public ContaBancaria(double saldo) {
		super();
		this.saldo = saldo;
	}
	
	public void depositar(double valor) {
		valor += saldo;
	}
	
	public void sacar(double valor) throws SaldoInsuficienteException {
		if(valor > saldo) {
			throw new SaldoInsuficienteException("Saldo insuficiente!, saldo atual: " + this.saldo); 
		} else {
			System.out.println("Saque concluido!");
		}
	}
}
