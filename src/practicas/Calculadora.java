package practicas;

public class Calculadora {
 
    private double resultado;
    
    public double getResultado() {
        return resultado;
    }
    
    public void setResultado(double resultado) {
        this.resultado = resultado;
    }
    
    public void multiplicar(double num1, double num2) {
        this.resultado = num1 * num2; 
    }
    
    public void dividir(double num1, double num2) {
        this.resultado = num1 / num2; 
    }
    
}