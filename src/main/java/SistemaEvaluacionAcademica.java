import java.util.Scanner;

public class SistemaEvaluacionAcademica {

    /**
     * Calcula el promedio de un arreglo de notas
     */
    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    /**
     * Retorna el literal (A, B, C, D, F) según el promedio
     */
    public static char obtenerLiteral(double promedio) {
        if (promedio >= 90) return 'A';
        else if (promedio >= 80) return 'B';
        else if (promedio >= 70) return 'C';
        else if (promedio >= 60) return 'D';
        else return 'F';
    }

    /**
     * Retorna true si aprueba (A, B o C), false si reprueba (D o F)
     */
    public static boolean estaAprobado(char literal) {
        return (literal == 'A' || literal == 'B' || literal == 'C');
    }

    /**
     * Muestra el resultado del estudiante
     */
    public static void mostrarResultado(String nombre, double[] notas) {
        double promedio = calcularPromedio(notas);
        char literal = obtenerLiteral(promedio);
        boolean aprobado = estaAprobado(literal);

        System.out.println("\nEstudiante: " + nombre);
        System.out.printf("Promedio: %.2f\n", promedio);
        System.out.println("Literal: " + literal);
        System.out.println("Resultado: " + (aprobado ? "Aprobado ✅" : "Reprobado ❌"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir cantidad de estudiantes
        System.out.print("Ingrese la cantidad de estudiantes: ");
        int cantidad = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        String[] nombres = new String[cantidad];
        double[][] notas = new double[cantidad][3]; // Todos tendrán 3 notas

        // Entrada de datos
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n--- Estudiante " + (i + 1) + " ---");
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                System.out.print("Nota " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
            }
            sc.nextLine(); // Limpiar buffer
        }

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        for (int i = 0; i < cantidad; i++) {
            mostrarResultado(nombres[i], notas[i]);
        }

        sc.close();
    }
}
