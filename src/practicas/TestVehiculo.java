package practicas;

public class TestVehiculo {

    public static void main(String[] args) {
        
        Vehiculo v1 = new Vehiculo("Mercedez", "GLC", "2027", "400.000$");
        
        System.out.println("Primer modelo");
        System.out.println("La marca es: "+ v1.getMarca());
        System.out.println("El modelo es: "+ v1.getModelo());
        System.out.println("El año es: "+ v1.getAnio());
        System.out.println("El valor es: "+ v1.getValor());

    }

}