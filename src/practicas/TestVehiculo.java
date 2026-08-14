package practicas;

public class TestVehiculo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vehiculo v1 = new Vehiculo();
		
		v1.setAnio("2027");
		v1.setMarca("Mercedez");
		v1.setModelo("GLC");
		v1.setValor("400.000$");
		
		System.out.println("Primer modelo");
		System.out.println("La marca es: "+ v1.getMarca());
		System.out.println("El modelo es: "+ v1.getModelo());
		System.out.println("El año es: "+ v1.getAnio());
		System.out.println("El valor es: "+ v1.getValor());

	}

}
