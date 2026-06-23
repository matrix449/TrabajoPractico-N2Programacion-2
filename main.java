import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        historial historial = new historial();

        int opcion = -1; // Inicializamos con un valor que no rompa el ciclo

        do {
            System.out.println("\n===== CALCULADORA =====");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Ver historial");
            System.out.println("0. Salir");

            System.out.print("Opcion: ");
            
            // 1. VALIDACIÓN DEL MENÚ: Corroboramos si ingresó un número entero
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                System.out.println("Error: Por favor, ingrese un número entero para la opción.");
                sc.next(); // Limpiamos el buffer para evitar un bucle infinito
                continue;  // Saltamos al inicio del ciclo 'do-while'
            }

            if (opcion >= 1 && opcion <= 4) {
                
                double num1 = 0;
                double num2 = 0;

                // 2. VALIDACIÓN DEL PRIMER NÚMERO
                System.out.print("Ingrese el primer numero: ");
                if (sc.hasNextDouble()) {
                    num1 = sc.nextDouble();
                } else {
                    System.out.println("Error: Entrada inválida. Debe ingresar un número.");
                    sc.next(); // Limpiamos el buffer
                    continue;
                }

                // 3. VALIDACIÓN DEL SEGUNDO NÚMERO
                System.out.print("Ingrese el segundo numero: ");
                if (sc.hasNextDouble()) {
                    num2 = sc.nextDouble();
                } else {
                    System.out.println("Error: Entrada inválida. Debe ingresar un número.");
                    sc.next(); // Limpiamos el buffer
                    continue;
                }

                operacion op = null;

                switch (opcion) {
                    case 1:
                        op = new suma(num1, num2);
                        break;
                    case 2:
                        op = new resta(num1, num2);
                        break;
                    case 3:
                        op = new multiplicacion(num1, num2);
                        break;
                    case 4:
                        op = new division(num1, num2);
                        break;
                }
                
                try {
                    double resultado = op.calcular();
                    System.out.println("Resultado: " + resultado);
                    historial.guardarOperacion(op);
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }

            } else if (opcion == 5) {
                historial.mostrarhistorial();
            } else if (opcion != 0) {
                System.out.println("Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado.");
        sc.close();
    }
}