public class Retangulo extends FormaGeometrica {
	private double base;
	private double altura;
	public Retangulo(String cor, double base, double altura) {
		super(cor);
		this.base = base;
		this.altura = altura;
	}
	public Retangulo(String cor, double lado) {
		this(cor, lado, lado);
	}
	
	public double calcularArea() {
		return base * altura;
	}
	public double calcularPerimetro() {
		return 2 * (base + altura);
	}
	
}
