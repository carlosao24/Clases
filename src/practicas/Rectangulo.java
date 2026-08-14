package practicas;

public class Rectangulo {
	
	private int base;
	private int altura;
	
	
	public int getBase() {
		return base;
	}
	public void setBase(int base) {
		this.base = base;
	}


	public int getAltura() {
		return altura;
	}
	public void setAltura(int altura) {
		this.altura = altura;
	}



	public int calcularArea(int valor1, int valor2) {
		int area = valor1 * valor2;
		return area;
	}
}
