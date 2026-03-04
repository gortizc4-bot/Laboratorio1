package Introduccion;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // VARIABLES GLOBALES (se usan en varios métodos)
    static List<String> estudiantes = new ArrayList<>();
    static List<Double> calificaciones = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al sistema de gestión de estudiantes.");

        while (true) {

            mostrarMenu();

            int opcion;

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
                continue;
            }

            if (opcion == 1) {
                agregarEstudiante(scanner);
            } else if (opcion == 2) {
                mostrarEstudiantes();
            } else if (opcion == 3) {
                calcularPromedio();
            } else if (opcion == 4) {
                mostrarMayorCalificacion();
            } else if (opcion == 5) {
                System.out.println("Saliendo del sistema...");
                break;
            } else {
                System.out.println("Opción no válida. Intente de nuevo.");
            }
        }

        scanner.close();
    }

    // MÉTODO PARA MOSTRAR MENÚ
    public static void mostrarMenu() {
        System.out.println("\n1. Agregar estudiante");
        System.out.println("2. Mostrar lista de estudiantes");
        System.out.println("3. Calcular promedio de calificaciones");
        System.out.println("4. Mostrar estudiante con la calificación más alta");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // MÉTODO PARA AGREGAR ESTUDIANTE
    public static void agregarEstudiante(Scanner scanner) {

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = scanner.nextLine();

        double calificacion;

        System.out.print("Ingrese la calificación del estudiante: ");

        try {
            calificacion = Double.parseDouble(scanner.nextLine());

            if (calificacion < 0 || calificacion > 100) {
                System.out.println("La calificación debe estar entre 0 y 100.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un número válido.");
            return;
        }

        estudiantes.add(nombre);
        calificaciones.add(calificacion);

        System.out.println("Estudiante agregado correctamente.");
    }

    // MÉTODO PARA MOSTRAR ESTUDIANTES
    public static void mostrarEstudiantes() {

        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        System.out.println("\nLista de estudiantes:");

        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println(estudiantes.get(i) +
                    " - Calificación: " + calificaciones.get(i));
        }
    }

    // MÉTODO PARA CALCULAR PROMEDIO
    public static void calcularPromedio() {

        if (calificaciones.isEmpty()) {
            System.out.println("No hay calificaciones registradas.");
            return;
        }

        double suma = 0;

        for (double c : calificaciones) {
            suma += c;
        }

        double promedio = suma / calificaciones.size();

        System.out.println("El promedio de calificaciones es: " + promedio);
    }

    // MÉTODO PARA MOSTRAR MAYOR CALIFICACIÓN
    public static void mostrarMayorCalificacion() {

        if (calificaciones.isEmpty()) {
            System.out.println("No hay calificaciones registradas.");
            return;
        }

        double maxCalificacion = calificaciones.get(0);
        String estudianteMax = estudiantes.get(0);

        for (int i = 1; i < calificaciones.size(); i++) {

            if (calificaciones.get(i) > maxCalificacion) {
                maxCalificacion = calificaciones.get(i);
                estudianteMax = estudiantes.get(i);
            }
        }

        System.out.println("El estudiante con la calificación más alta es: "
                + estudianteMax + " con " + maxCalificacion);
    }
}



