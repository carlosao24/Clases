package practicas;

public class TestPlato {
    public static void main(String[] args) {
        
        Plato platoA = new Plato("Ensalada César", "Entrada", 15000.5f, true);
        Plato platoB = new Plato("Corte de res", "Plato fuerte", 35000.0f, true);
        Plato platoC = new Plato("Tiramisú", "Postre", 12000.0f, false);
        
        System.out.println("--- PLATOS ---");
        System.out.println(platoA.getNombre() + " - " + platoA.getTipo() + " - $" + platoA.getPrecio() + " - Disponible: " + platoA.isDisponible());
        System.out.println(platoB.getNombre() + " - " + platoB.getTipo() + " - $" + platoB.getPrecio() + " - Disponible: " + platoB.isDisponible());
        System.out.println(platoC.getNombre() + " - " + platoC.getTipo() + " - $" + platoC.getPrecio() + " - Disponible: " + platoC.isDisponible());
    }
}