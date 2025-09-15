package UI;

import generador.GeneradorRFC;
import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.println("--- Generador de RFC ---");

        System.out.print("Ingrese Apellido Paterno: ");
        String paterno = scanner.nextLine();

        System.out.print("Ingrese Apellido Materno (o presione Enter si no tiene): ");
        String materno = scanner.nextLine();

        System.out.print("Ingrese Primer Nombre: ");
        String nombre = scanner.nextLine();

        int anio = 0, mes = 0, dia = 0;

        try {
            System.out.print("Ingrese Año de Nacimiento (YYYY): ");
            anio = Integer.parseInt(scanner.nextLine());

            System.out.print("Ingrese Mes de Nacimiento (1-12): ");
            mes = Integer.parseInt(scanner.nextLine());

            System.out.print("Ingrese Dia de Nacimiento (1-31): ");
            dia = Integer.parseInt(scanner.nextLine());

        } catch (NumberFormatException e) {
            System.err.println("Error: El año, mes y día deben ser numeros.");
            scanner.close();
            return; // Termina la ejecución si hay un error
        }

        if (paterno.trim().isEmpty() || nombre.trim().isEmpty()) {
             System.err.println("Error: El apellido paterno y el nombre no pueden estar vacios.");
             scanner.close();
             return;
        }

        GeneradorRFC generador = new GeneradorRFC();
        String rfc = generador.generar(paterno, materno, nombre, anio, mes, dia);

        System.out.println("\n----------------------------------");
        System.out.println("RFC Generado: " + rfc);
        System.out.println("----------------------------------");

        scanner.close();
    }
}
