
public class suma extends operacion {
    public suma(double num1, double num2) {
        super(num1, num2);
    }
    @Override
    public double calcular() {
        return num1 + num2;
    }
}