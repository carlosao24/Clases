package practicas;

public class TestRectangulo {

	public static void main(String[] args) {
		
		Rectangulo r1 = new Rectangulo();
		
	r1.setAltura(9);
	r1.setBase(5);
	
	int res = r1.calcularArea(r1.getBase(), r1.getAltura());
	System.out.println("La area es: "+res);
	
	}
	
}
	