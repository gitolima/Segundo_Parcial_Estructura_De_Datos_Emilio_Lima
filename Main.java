import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDobleCircular lista = new ListaDobleCircular();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opción: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    int datoInicio = leerEntero(scanner, "Ingrese el dato a insertar al inicio: ");
                    lista.insertarAlInicio(datoInicio);
                    lista.imprimir();
                    break;

                case 2:
                    int datoFinal = leerEntero(scanner, "Ingrese el dato a insertar al final: ");
                    lista.insertarAlFinal(datoFinal);
                    lista.imprimir();
                    break;

                case 3:
                    lista.eliminarAlInicio();
                    lista.imprimir();
                    break;

                case 4:
                    lista.eliminarAlFinal();
                    lista.imprimir();
                    break;

                case 5:
                    int buscado = leerEntero(scanner, "Ingrese el elemento a buscar: ");
                    if (lista.buscarElemento(buscado)) {
                        System.out.println("Resultado: Elemento encontrado.");
                    } else {
                        System.out.println("Resultado: Elemento no encontrado.");
                    }
                    break;

                case 6:
                    lista.imprimir();
                    break;

                case 7:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
                    break;
            }

            System.out.println();
        } while (opcion != 7);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("========================================");
        System.out.println("LISTA DOBLEMENTE ENLAZADA CIRCULAR");
        System.out.println("========================================");
        System.out.println("1. Insertar al inicio");
        System.out.println("2. Insertar al final");
        System.out.println("3. Eliminar al inicio");
        System.out.println("4. Eliminar al final");
        System.out.println("5. Buscar elemento");
        System.out.println("6. Imprimir lista");
        System.out.println("7. Salir");
        System.out.println("========================================");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                scanner.nextLine();
            }
        }
    }
}
