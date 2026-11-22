import java.util.Scanner;

/**
 * Menú principal para los árboles AVL, Red-Black y el Árbol de Expresión Aritmética.
 * <p>
 * Cada árbol cuenta con su propio submenú, desde el cual se pueden
 * realizar las operaciones correspondientes y regresar al menú principal.
 *
 * @author Equipo 5
 * @version 1.0
 */
public class Main {

    /** Objeto Scanner compartido para leer todas las entradas desde consola. */
    private static Scanner sc = new Scanner(System.in);

    /**
     * Punto de entrada del programa. Crea una instancia de cada árbol y
     * muestra el menú principal hasta que el usuario elija salir.
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        ArbolAVL avl = new ArbolAVL();
        ArbolRedBlack rb = new ArbolRedBlack();
        ArbolAritmetica aritmetica = new ArbolAritmetica();
        aritmetica.escaner = sc;

        int opcion;
        do {
            System.out.println("\n*** MENÚ PRINCIPAL ***");
            System.out.println("1. Árbol AVL");
            System.out.println("2. Árbol Red Black");
            System.out.println("3. Árbol de Expresión Aritmética");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1: menuAVL(avl);
                break;
                case 2: menuRedBlack(rb); 
                break;
                case 3: menuAritmetica(aritmetica); 
                break;
                case 0: System.out.println("Saliendo del programa..."); 
                break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /**
     * Muestra el submenú del árbol AVL y ejecuta la operación elegida:
     * agregar clave, buscar un valor, eliminar clave o mostrar el árbol.
     *
     * @param avl el árbol AVL sobre el cual se realizan las operaciones
     */
    private static void menuAVL(ArbolAVL avl) {
        int opcion;
        do {
            System.out.println("\n--- ÁRBOL AVL ---");
            System.out.println("1. Agregar clave");
            System.out.println("2. Buscar un valor");
            System.out.println("3. Eliminar clave");
            System.out.println("4. Mostrar árbol");
            System.out.println("0. Regresar");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    avl.insertar(leerEntero("Clave a agregar: "));
                    System.out.println("Clave agregada.");
                    break;
                case 2:
                    int valor = leerEntero("Valor a buscar: ");
                    Nodo encontrado = avl.buscar(valor);
                    System.out.println(encontrado != null
                            ? "Valor " + valor + " encontrado."
                            : "Valor " + valor + " no encontrado.");
                    break;
                case 3:
                    avl.eliminar(leerEntero("Clave a eliminar: "));
                    System.out.println("Clave eliminada.");
                    break;
                case 4:
                    avl.imprimirArbol();
                    break;
                case 0: 
                    break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /**
     * Muestra el submenú del árbol Red Black y ejecuta la operación elegida:
     * agregar clave, eliminar clave o mostrar el árbol.
     *
     * @param rb el árbol Red Black sobre el cual se realizan las operaciones
     */
    private static void menuRedBlack(ArbolRedBlack rb) {
        int opcion;
        do {
            System.out.println("\n--- ÁRBOL RED BLACK ---");
            System.out.println("1. Agregar clave");
            System.out.println("2. Eliminar clave");
            System.out.println("3. Mostrar árbol");
            System.out.println("0. Regresar");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    rb.insertar(leerEntero("Clave a agregar: "));
                    System.out.println("Clave agregada.");
                    break;
                case 2:
                    rb.eliminar(leerEntero("Clave a eliminar: "));
                    System.out.println("Clave eliminada.");
                    break;
                case 3:
                    rb.imprimirArbol();
                    break;
                case 0: break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /**
     * Muestra el submenú del árbol de expresión aritmética y ejecuta la
     * operación elegida: ingresar expresión, mostrar el árbol o resolverla.
     * Las excepciones por expresiones mal formadas se capturan para que
     * el programa no termine abruptamente.
     *
     * @param arbol el árbol de expresión aritmética sobre el cual se trabaja
     */
    private static void menuAritmetica(ArbolAritmetica arbol) {
        int opcion;
        do {
            System.out.println("\n--- ÁRBOL DE EXPRESIÓN ARITMÉTICA ---");
            System.out.println("1. Ingresar expresión");
            System.out.println("2. Mostrar árbol");
            System.out.println("3. Resolver");
            System.out.println("0. Regresar");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    try {
                        arbol.ingresaExpresion();
                    } catch (Exception e) {
                        System.out.println("Expresión inválida.");
                    }
                    break;
                case 2:
                    arbol.mostrarArbol();
                    break;
                case 3:
                    try {
                        arbol.resultado();
                    } catch (Exception e) {
                        System.out.println("Expresion inválida.");
                    }
                    break;
                case 0: break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /**
     * Lee un número entero desde consola. Si la entrada no es válida,
     * muestra un mensaje y vuelve a solicitarla hasta obtener un entero.
     *
     * @param mensaje texto que se muestra al usuario antes de leer la entrada
     * @return el número entero ingresado por el usuario
     */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }
}