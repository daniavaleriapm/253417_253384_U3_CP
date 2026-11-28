import java.util.Scanner;

/**
 * Clase principal del programa (contiene el método main).
 */
public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Indice indice = new Indice();
        int opcion;

        do {
            System.out.println("\n===== ÍNDICE DE LIBRO DE TEXTO =====");
            System.out.println("1. Registrar unidad");
            System.out.println("2. Agregar tema o subtema");
            System.out.println("3. Generar lista de temas (por prioridad)");
            System.out.println("4. Calcular cantidad de subtemas");
            System.out.println("5. Mostrar estructura del índice");
            System.out.println("6. Cargar ejemplo del caso práctico");
            System.out.println("0. Salir");
            opcion = leerEntero(sc, "Elige una opción: ");

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la unidad: ");
                    String unidad = sc.nextLine();
                    int pagU = leerEntero(sc, "Página: ");
                    if (indice.agregarUnidad(unidad, pagU)) {
                        System.out.println("Unidad registrada.");
                    } else {
                        System.out.println("Ya existe una unidad registrada.");
                    }
                    break;
                case 2:
                    System.out.print("Nombre de la unidad o tema padre: ");
                    String padre = sc.nextLine();
                    System.out.print("Nombre del nuevo tema/subtema: ");
                    String titulo = sc.nextLine();
                    int pag = leerEntero(sc, "Página: ");
                    mostrarResultado(indice.agregarElemento(padre, titulo, pag));
                    break;
                case 3:
                    System.out.println("\n--- Lista priorizada (temas antes que subtemas) ---");
                    indice.listarPorPrioridad();
                    break;
                case 4:
                    System.out.println("El libro contiene " + indice.contarSubtemas() + " subtemas.");
                    break;
                case 5:
                    System.out.println();
                    indice.mostrarEstructura();
                    break;
                case 6:
                    indice.cargarEjemplo();
                    System.out.println("Ejemplo cargado.");
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    private static void mostrarResultado(int codigo) {
        switch (codigo) {
            case Indice.OK:
                System.out.println("Elemento agregado correctamente.");
                break;
            case Indice.PADRE_NO_EXISTE:
                System.out.println("No se encontró el padre indicado.");
                break;
            case Indice.PADRE_LLENO:
                System.out.println("Ese elemento ya tiene dos hijos (árbol binario).");
                break;
            case Indice.PADRE_ES_SUBTEMA:
                System.out.println("Un subtema no puede tener hijos.");
                break;
            case Indice.SIN_UNIDAD:
                System.out.println("Primero registra la unidad.");
                break;
        }
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número entero válido.");
            }
        }
    }
}
