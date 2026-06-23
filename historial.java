import java.util.ArrayList;

public class historial {

    private ArrayList<String> historial;

    public historial() {
        historial = new ArrayList<>();
    }

    public void guardarOperacion(operacion op) {

        double resultado = op.calcular();

        historial.add(
                op.getClass().getSimpleName()
                        + ": "
                        + op.getNum1()
                        + " , "
                        + op.getNum2()
                        + " = "
                        + resultado
        );
    }

    public void mostrarhistorial() {

        System.out.println("\n===== HISTORIAL =====");

        for (String operacion : historial) {
            System.out.println(operacion);
        }
    }
}