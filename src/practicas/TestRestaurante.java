package practicas;

public class TestRestaurante {
    public static void main(String[] args) {
        
        Restaurante rest1 = new Restaurante("El Corral", "Calle 100 # 15-20", 4.5f);
        Restaurante rest2 = new Restaurante("Frisby", "Av. Caracas # 52-10", 4.2f);
        
        System.out.println("--- RESTAURANTES ---");
        System.out.println("Restaurante 1: " + rest1.getNombre() + " | " + rest1.getDireccion() + " | Cal: " + rest1.getCalificacion());
        System.out.println("Restaurante 2: " + rest2.getNombre() + " | " + rest2.getDireccion() + " | Cal: " + rest2.getCalificacion());
    }
}