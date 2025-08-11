import java.util.Scanner;

public class semana3E2 {

    public static void main(String[] args) {
        iniciarSesion();
    }

    public static void mostrarMenu() {
        System.out.println("\n1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
        System.out.print("\nOpción: ");
    }

    public static void consultarSaldo(double saldo) {
        System.out.printf("Su saldo actual es: Q%.2f%n", saldo);
    }

    public static void depositarDinero(double[] saldo) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el monto a depositar: Q");
        double monto = sc.nextDouble();

        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
        } else {
            saldo[0] += monto;
            System.out.printf("Depósito exitoso. Nuevo saldo: Q%.2f%n", saldo[0]);
        }
    }

    public static void retirarDinero(double[] saldo) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el monto a retirar: Q");
        double monto = sc.nextDouble();

        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
        } else if (monto > saldo[0]) {
            System.out.println("Fondos insuficientes.");
        } else {
            saldo[0] -= monto;
            System.out.printf("Retiro exitoso. Nuevo saldo: Q%.2f%n", saldo[0]);
        }
    }

    public static void iniciarSesion() {
        Scanner sc = new Scanner(System.in);
        double[] saldo = {1500.00}; 

        System.out.println("------BIENVENIDO-------");

        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    consultarSaldo(saldo[0]);
                    break;
                case 2:
                    depositarDinero(saldo);
                    break;
                case 3:
                    retirarDinero(saldo);
                    break;
                case 4:
                    System.out.println("Gracias por su preferencia :) . ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 4);
    }
}
