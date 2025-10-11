
public abstract class FormaGeometrica implements Desenhavel {
	protected String cor;

	public FormaGeometrica(String cor) {
		super();
		this.cor = cor;
	}
	
	public abstract double calcularArea();
	public abstract double calcularPerimetro();
	
	public void desenhar() {
		System.out.println("Desenhando uma forma de cor " + this.cor);
	}
}


