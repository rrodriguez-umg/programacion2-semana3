import java.util.Scanner;

public class semana3E1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("¿Cuántas notas ingresará? ");
        int cantidad = sc.nextInt();

        if (cantidad <= 0) {
            System.out.println("Cantidad de notas inválida. Debe ser mayor que cero.");
        } else {
            double[] notas = new double[cantidad];
            for (int i = 0; i < cantidad; i++) {
                System.out.print("Ingrese nota" + (i + 1) + ": ");
                notas[i] = sc.nextDouble();
            }
            mostrarResultado(nombre, notas);
        }
        sc.close();
    }

    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    public static char obtenerLiteral(double promedio) {
        if (promedio >= 90) return 'A';
        else if (promedio >= 80) return 'B';
        else if (promedio >= 70) return 'C';
        else if (promedio >= 60) return 'D';
        else return 'F';
    }

    public static boolean estaAprobado(char literal) {
        return literal == 'A' || literal == 'B' || literal == 'C';
    }

    public static void mostrarResultado(String nombre, double[] notas) {
        double promedio = calcularPromedio(notas);
        char literal = obtenerLiteral(promedio);
        boolean aprobado = estaAprobado(literal);

        System.out.println("\n--- Resultado del Estudiante ---");
        System.out.println("Nombre: " + nombre);
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.println("Calificación literal: " + literal);
        System.out.println("Estado: " + (aprobado ? "Aprobado" : "Reprobado"));
    }
}