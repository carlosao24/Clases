package practicas;

public class TestCalculadora {

    public static void main(String[] args) {
        
        Calculadora miCalculadora = new Calculadora();
        
        miCalculadora.multiplicar(10, 5);
        System.out.println("El resultado de la multiplicación es: " + miCalculadora.getResultado());
        
        miCalculadora.dividir(10, 5);
        System.out.println("El resultado de la división es: " + miCalculadora.getResultado());

    }

}