import java.util.List;
import java.util.ArrayList;
public class TelaDeDesenho {
	public static void main(String[] args) {
		List<FormaGeometrica> minhasFormas = new ArrayList<>();
		
		minhasFormas.add(new Circulo("Rosa", 5));
		minhasFormas.add(new Retangulo("Vermelho", 12, 20));
		minhasFormas.add(new Retangulo("Roxo", 15));
		
		 for (FormaGeometrica forma : minhasFormas) {
	            System.out.println("Tipo da forma: " + forma.getClass().getSimpleName());
	            System.out.println("Área: " + forma.calcularArea());
	            System.out.println("Perímetro: " + forma.calcularPerimetro());
	            forma.desenhar();
	        }
			
	}
}
