import java.util.LinkedList;
import java.util.Queue;

/**
 * Árbol Rojo-Negro. Utiliza un nodo centinela {@code nil} (negro)
 * en lugar de {@code null} para representar las hojas vacías.
 *
 * Requiere que {@link Nodo} tenga los campos {@code padre} y {@code rojo}.
 *
 * @author Equipo 5
 * @version 1.0
 */
public class ArbolRedBlack {

    /** Constante para el color rojo. */
    private static final boolean ROJO = true;

    /** Constante para el color negro. */
    private static final boolean NEGRO = false;

    /** Nodo centinela (T.nil): siempre negro. */
    private final Nodo nil;

    /** Nodo raíz del árbol (T.raiz). */
    public Nodo raiz;

    /**
     * Constructor por defecto: crea un árbol vacío con su centinela.
     */
    public ArbolRedBlack() {
        nil = new Nodo(0);
        nil.rojo = NEGRO;
        nil.padre = nil;
        nil.hIzquierdo = nil;
        nil.hDerecho = nil;
        raiz = nil;
    }

    // Búsqueda
    /**
     * Busca un valor en el árbol.
     *
     * @param valor valor a buscar
     * @return el nodo encontrado o {@code nil} si no existe
     */
    private Nodo buscarNodo(int valor) {
        Nodo x = raiz;
        while (x != nil && valor != x.valor) {
            x = (valor < x.valor) ? x.hIzquierdo : x.hDerecho;
        }
        return x;
    }

    /**
     * Busca un valor en el árbol.
     *
     * @param valor valor a buscar
     * @return el nodo encontrado o {@code null} si no existe
     */
    public Nodo buscar(int valor) {
        Nodo n = buscarNodo(valor);
        return (n == nil) ? null : n;
    }

    // Rotaciones
    /**
     * LEFT-ROTATE(T, x): rotación simple a la izquierda.
     *
     * @param x nodo sobre el cual se rota
     */
    private void rotarIzquierda(Nodo x) {
        Nodo y = x.hDerecho;
        x.hDerecho = y.hIzquierdo;
        if (y.hIzquierdo != nil) {
            y.hIzquierdo.padre = x;
        }
        y.padre = x.padre;
        if (x.padre == nil) {
            raiz = y;
        } else if (x == x.padre.hIzquierdo) {
            x.padre.hIzquierdo = y;
        } else {
            x.padre.hDerecho = y;
        }
        y.hIzquierdo = x;
        x.padre = y;
    }

    /**
     * RIGHT-ROTATE(T, x): rotación simple a la derecha.
     *
     * @param x nodo sobre el cual se rota
     */
    private void rotarDerecha(Nodo x) {
        Nodo y = x.hIzquierdo;
        x.hIzquierdo = y.hDerecho;
        if (y.hDerecho != nil) {
            y.hDerecho.padre = x;
        }
        y.padre = x.padre;
        if (x.padre == nil) {
            raiz = y;
        } else if (x == x.padre.hDerecho) {
            x.padre.hDerecho = y;
        } else {
            x.padre.hIzquierdo = y;
        }
        y.hDerecho = x;
        x.padre = y;
    }

    // Inserción
    /**
     * Inserta un valor en el árbol (RB-INSERT). Si el valor ya existe,
     * no se inserta (igual que en el AVL).
     *
     * @param valor valor entero a insertar
     */
    public void insertar(int valor) {
        if (buscarNodo(valor) != nil) {
            return;
        }

        Nodo z = new Nodo(valor);
        Nodo y = nil;
        Nodo x = raiz;

        while (x != nil) {
            y = x;
            if (z.valor < x.valor) {
                x = x.hIzquierdo;
            } else {
                x = x.hDerecho;
            }
        }

        z.padre = y;
        if (y == nil) {
            raiz = z;
        } else if (z.valor < y.valor) {
            y.hIzquierdo = z;
        } else {
            y.hDerecho = z;
        }

        z.hIzquierdo = nil;
        z.hDerecho = nil;
        z.rojo = ROJO;
        insertarFixup(z);
    }

    /**
     * RB-INSERT-FIXUP(T, z): restaura las propiedades rojo-negro tras insertar.
     *
     * @param z nodo recién insertado
     */
    private void insertarFixup(Nodo z) {
        while (z.padre.rojo == ROJO) {
            if (z.padre == z.padre.padre.hIzquierdo) {
                Nodo y = z.padre.padre.hDerecho; // tío
                if (y.rojo == ROJO) {
                    z.padre.rojo = NEGRO;
                    y.rojo = NEGRO;
                    z.padre.padre.rojo = ROJO;
                    z = z.padre.padre;
                } else {
                    if (z == z.padre.hDerecho) {
                        z = z.padre;
                        rotarIzquierda(z);
                    }
                    z.padre.rojo = NEGRO;
                    z.padre.padre.rojo = ROJO;
                    rotarDerecha(z.padre.padre);
                }
            } else {
                Nodo y = z.padre.padre.hIzquierdo; // tío
                if (y.rojo == ROJO) {
                    z.padre.rojo = NEGRO;
                    y.rojo = NEGRO;
                    z.padre.padre.rojo = ROJO;
                    z = z.padre.padre;
                } else {
                    if (z == z.padre.hIzquierdo) {
                        z = z.padre;
                        rotarDerecha(z);
                    }
                    z.padre.rojo = NEGRO;
                    z.padre.padre.rojo = ROJO;
                    rotarIzquierda(z.padre.padre);
                }
            }
        }
        raiz.rojo = NEGRO;
    }

    // Eliminación
    /**
     * RB-TRANSPLANT(T, u, v): reemplaza el subárbol de u por el de v.
     *
     * @param u nodo a reemplazar
     * @param v nodo que lo sustituye
     */
    private void trasplantar(Nodo u, Nodo v) {
        if (u.padre == nil) {
            raiz = v;
        } else if (u == u.padre.hIzquierdo) {
            u.padre.hIzquierdo = v;
        } else {
            u.padre.hDerecho = v;
        }
        v.padre = u.padre;
    }

    /**
     * TREE-MINIMUM: nodo con el menor valor de un subárbol.
     *
     * @param x raíz del subárbol
     * @return el nodo mínimo
     */
    private Nodo minimo(Nodo x) {
        while (x.hIzquierdo != nil) {
            x = x.hIzquierdo;
        }
        return x;
    }

    /**
     * Elimina un valor del árbol (RB-DELETE). Si no existe, no hace nada.
     *
     * @param valor valor a eliminar
     */
    public void eliminar(int valor) {
        Nodo z = buscarNodo(valor);
        if (z == nil) {
            return;
        }

        Nodo y = z;
        boolean yColorOriginal = y.rojo;
        Nodo x;

        if (z.hIzquierdo == nil) {
            x = z.hDerecho;
            trasplantar(z, z.hDerecho);
        } else if (z.hDerecho == nil) {
            x = z.hIzquierdo;
            trasplantar(z, z.hIzquierdo);
        } else {
            y = minimo(z.hDerecho);
            yColorOriginal = y.rojo;
            x = y.hDerecho;
            if (y.padre == z) {
                x.padre = y;
            } else {
                trasplantar(y, y.hDerecho);
                y.hDerecho = z.hDerecho;
                y.hDerecho.padre = y;
            }
            trasplantar(z, y);
            y.hIzquierdo = z.hIzquierdo;
            y.hIzquierdo.padre = y;
            y.rojo = z.rojo;
        }

        if (yColorOriginal == NEGRO) {
            eliminarFixup(x);
        }

        // Se deja el centinela limpio
        nil.padre = nil;
        nil.hIzquierdo = nil;
        nil.hDerecho = nil;
    }

    /**
     * RB-DELETE-FIXUP(T, x): restaura las propiedades rojo-negro tras eliminar.
     *
     * @param x nodo con "negro extra"
     */
    private void eliminarFixup(Nodo x) {
        while (x != raiz && x.rojo == NEGRO) {
            if (x == x.padre.hIzquierdo) {
                Nodo w = x.padre.hDerecho; // hermano
                if (w.rojo == ROJO) {
                    w.rojo = NEGRO;
                    x.padre.rojo = ROJO;
                    rotarIzquierda(x.padre);
                    w = x.padre.hDerecho;
                }
                if (w.hIzquierdo.rojo == NEGRO && w.hDerecho.rojo == NEGRO) {
                    w.rojo = ROJO;
                    x = x.padre;
                } else {
                    if (w.hDerecho.rojo == NEGRO) {
                        w.hIzquierdo.rojo = NEGRO;
                        w.rojo = ROJO;
                        rotarDerecha(w);
                        w = x.padre.hDerecho;
                    }
                    w.rojo = x.padre.rojo;
                    x.padre.rojo = NEGRO;
                    w.hDerecho.rojo = NEGRO;
                    rotarIzquierda(x.padre);
                    x = raiz;
                }
            } else {
                Nodo w = x.padre.hIzquierdo; // hermano
                if (w.rojo == ROJO) {
                    w.rojo = NEGRO;
                    x.padre.rojo = ROJO;
                    rotarDerecha(x.padre);
                    w = x.padre.hIzquierdo;
                }
                if (w.hDerecho.rojo == NEGRO && w.hIzquierdo.rojo == NEGRO) {
                    w.rojo = ROJO;
                    x = x.padre;
                } else {
                    if (w.hIzquierdo.rojo == NEGRO) {
                        w.hDerecho.rojo = NEGRO;
                        w.rojo = ROJO;
                        rotarIzquierda(w);
                        w = x.padre.hIzquierdo;
                    }
                    w.rojo = x.padre.rojo;
                    x.padre.rojo = NEGRO;
                    w.hIzquierdo.rojo = NEGRO;
                    rotarDerecha(x.padre);
                    x = raiz;
                }
            }
        }
        x.rojo = NEGRO;
    }

    // Impresión
    /**
     * Devuelve la letra del color de un nodo: R (rojo) o N (negro).
     */
    private String color(Nodo n) {
        return n.rojo ? "R" : "N";
    }

    /**
     * Imprime el árbol nivel por nivel, mostrando cada nodo con su color
     * y sus hijos izquierdo y derecho.
     */
    public void imprimirArbol() {
        if (raiz == nil) {
            System.out.println("El arbol esta vacio.");
            return;
        }

        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        int nivel = 0;

        while (!cola.isEmpty()) {
            int tamanio = cola.size();
            System.out.println("Nivel " + nivel + ":");

            while (tamanio > 0) {
                Nodo actual = cola.poll();
                System.out.print("[" + actual.valor + " " + color(actual) + "] ");

                if (actual.hIzquierdo != nil) {
                    cola.add(actual.hIzquierdo);
                    System.out.print("(Izq: " + actual.hIzquierdo.valor
                            + " " + color(actual.hIzquierdo) + ") ");
                }
                if (actual.hDerecho != nil) {
                    cola.add(actual.hDerecho);
                    System.out.print("(Der: " + actual.hDerecho.valor
                            + " " + color(actual.hDerecho) + ") ");
                }

                System.out.print(" | ");
                tamanio--;
            }

            System.out.println("\n");
            nivel++;
        }
    }
}
