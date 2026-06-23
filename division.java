
public class division extends operacion {
    public division(double num1, double num2) {
        super(num1, num2);
    }

    @Override
    public double calcular() {
        if (num2 == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        return num1 / num2;
    }
}
