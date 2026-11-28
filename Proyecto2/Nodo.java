/**
 * Nodo binario genérico compartido por varias estructuras del proyecto:
 * ArbolAVL: usa el campo numérico 'valor'.
 * ArbolRedBlack: usa el campo numérico 'valor'
 * ArbolAritmetica: usa el campo 'caracter' para guardar
 * Un nodo se considera "de expresión" cuando {caracter != null};
 * en caso contrario se interpreta como un nodo numérico.
 *
 * @author Equipo 5
 * @version 1.0
 */
public class Nodo {

    // Campos para árboles numéricos (AVL / Red-Black)

    /** Valor entero almacenado en el nodo (árboles AVL y Red-Black). */
    int valor;

    /**
     * Altura del nodo. Se inicializa en 1 para nodos numéricos y en 0 para
     * nodos de expresión.
     */
    int altura;

    // Campos para el árbol de expresión aritmética
    /**
     * Contenido del nodo en un árbol de expresión: un operando o un operador
     */
    String caracter;

    //Referencias a los hijos (comunes a todos los árboles)

    /** Hijo derecho; {@code null} si no existe. */
    Nodo hDerecho;

    /** Hijo izquierdo; {@code null} si no existe. */
    Nodo hIzquierdo;

    // Campos exclusivos del árbol Red-Black

    /** Referencia al padre del nodo (usado por Red-Black). */
    Nodo padre;

    /** Color del nodo en Red-Black: {@code true} = rojo, {@code false} = negro. */
    boolean rojo;


    // Constructores
    /**
     * Crea un nodo hoja numérico (para AVL y Red-Black).
     * El campo {@code caracter} queda en {@code null} y la altura en 1.
     *
     * @param valor valor entero que almacenará el nodo
     */
    public Nodo(int valor) {
        this.valor = valor;
        this.altura = 1; // una hoja recién creada tiene altura 1
    }

    /**
     * Crea un nodo hoja para el árbol de expresión (operando u operador sin hijos).
     * Los campos numéricos no se utilizan y quedan en 0.
     *
     * @param caracter operando u operador representado como cadena
     */
    public Nodo(String caracter) {
        this.caracter = caracter;
        // valor y altura quedan en 0 y los hijos en null por defecto
    }

    public Nodo(String caracter, Nodo hDerecho, Nodo hIzquierdo) {
        this.caracter = caracter;
        this.hDerecho = hDerecho;
        this.hIzquierdo = hIzquierdo;
        // valor y altura quedan en 0 por defecto
    }


    // Getters / Setters

     /**
     * Obtiene el valor entero almacenado en el nodo.
     *
     * @return el valor entero del nodo
     */
    public int getValor() { 
        return valor; 
    }

    /**
     * Asigna o actualiza el valor entero almacenado en el nodo.
     *
     * @param valor el nuevo valor entero del nodo
     */
    public void setValor(int valor) { 
        this.valor = valor; 
    }

    /**
     * Obtiene la altura del nodo.
     *
     * @return la altura actual del nodo
     */
    public int getAltura() { 
        return altura; 
    }

    /**
     * Asigna o actualiza la altura del nodo.
     *
     * @param altura la nueva altura del nodo
     */
    public void setAltura(int altura) { 
        this.altura = altura; 
    }

     /**
     * Obtiene el hijo derecho del nodo actual.
     *
     * @return el nodo hijo derecho, o {@code null} si no tiene
     */
    public Nodo getDerecho() { 
        return hDerecho; 
    }

     /**
     * Asigna o actualiza el hijo derecho del nodo.
     *
     * @param derecho el nuevo nodo hijo derecho
     */
    public void setDerecho(Nodo hDerecho) { 
        this.hDerecho = hDerecho; 
    }

    /**
     * Obtiene el hijo izquierdo del nodo actual.
     *
     * @return el nodo hijo izquierdo, o {@code null} si no tiene
     */
    public Nodo getIzquierdo() { 
        return hIzquierdo; 
    }

    /**
     * Asigna o actualiza el hijo izquierdo del nodo.
     *
     * @param izquierdo el nuevo nodo hijo izquierdo
     */
    public void setIzquierdo(Nodo hIzquierdo) { 
        this.hIzquierdo = hIzquierdo; 
    }

    // Expresión aritmética
    public String getCaracter() { 
        return caracter; 
    }
    
     /**
     * Asigna o actualiza el valor almacenado en el nodo.
     *
     * @param caracter el nuevo valor o símbolo para el nodo
     */
    public void setCaracter(String caracter) { 
        this.caracter = caracter; 
    }


    // Utilidades

   /**
     * Verifica si el nodo actual es una hoja (no tiene hijos).
     *
     * @return {@code true} si tanto el hijo derecho como el izquierdo son {@code null};
     *         {@code false} en caso contrario
     */
    public boolean esHoja() {
        return hDerecho == null && hIzquierdo == null;
    }

    /**
     * Imprime en consola el contenido del nodo seguido de un salto de línea.
     */
    public void imprimirNodo() {
        if (caracter != null) {
            System.out.println(caracter);
        } else {
            System.out.println(valor);
        }
    }
}
