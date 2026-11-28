import java.util.LinkedList;
import java.util.Queue;

/**
 * Proceso del caso práctico: modela el índice de un libro de texto
 * usando un árbol binario implementado de forma artesanal.
 *
 * Raíz = Unidad -> hijos = Temas -> hijos = Subtemas.
 */
public class Indice {

    // Códigos de resultado de agregarElemento
    public static final int OK = 0;
    public static final int PADRE_NO_EXISTE = 1;
    public static final int PADRE_LLENO = 2;
    public static final int PADRE_ES_SUBTEMA = 3;
    public static final int SIN_UNIDAD = 4;

    private NodoIndice raiz;

    // ---------- Funcionalidad 1: almacenar nombre y página ----------

    /** Registra la unidad (raíz del árbol). Devuelve false si ya existe una. */
    public boolean agregarUnidad(String titulo, int pagina) {
        if (raiz != null) {
            return false;
        }
        raiz = new NodoIndice(titulo, pagina, Tipo.UNIDAD);
        return true;
    }

    /**
     * Agrega un tema (si el padre es la unidad) o un subtema (si el padre es
     * un tema). Cada nodo admite como máximo dos hijos (izquierdo y derecho).
     */
    public int agregarElemento(String tituloPadre, String titulo, int pagina) {
        if (raiz == null) {
            return SIN_UNIDAD;
        }
        NodoIndice padre = buscar(raiz, tituloPadre);
        if (padre == null) {
            return PADRE_NO_EXISTE;
        }
        if (padre.getTipo() == Tipo.SUBTEMA) {
            return PADRE_ES_SUBTEMA;
        }
        Tipo tipoHijo = (padre.getTipo() == Tipo.UNIDAD) ? Tipo.TEMA : Tipo.SUBTEMA;
        NodoIndice nuevo = new NodoIndice(titulo, pagina, tipoHijo);

        if (padre.getIzquierdo() == null) {
            padre.setIzquierdo(nuevo);
        } else if (padre.getDerecho() == null) {
            padre.setDerecho(nuevo);
        } else {
            return PADRE_LLENO;
        }
        return OK;
    }

    /** Búsqueda recursiva (preorden) por título. */
    private NodoIndice buscar(NodoIndice actual, String titulo) {
        if (actual == null) {
            return null;
        }
        if (actual.getTitulo().equalsIgnoreCase(titulo)) {
            return actual;
        }
        NodoIndice encontrado = buscar(actual.getIzquierdo(), titulo);
        if (encontrado != null) {
            return encontrado;
        }
        return buscar(actual.getDerecho(), titulo);
    }

    // ---------- Funcionalidad 2: lista de temas priorizados ----------

    /**
     * Recorrido por niveles (anchura) con una cola: primero la unidad,
     * luego TODOS los temas y después los subtemas.
     */
    public void listarPorPrioridad() {
        if (raiz == null) {
            System.out.println("El índice está vacío.");
            return;
        }
        Queue<NodoIndice> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoIndice actual = cola.poll();
            System.out.println(actual);
            if (actual.getIzquierdo() != null) {
                cola.add(actual.getIzquierdo());
            }
            if (actual.getDerecho() != null) {
                cola.add(actual.getDerecho());
            }
        }
    }

    // ---------- Funcionalidad 3: cantidad de subtemas ----------

    public int contarSubtemas() {
        return contarSubtemas(raiz);
    }

    private int contarSubtemas(NodoIndice nodo) {
        if (nodo == null) {
            return 0;
        }
        int actual = (nodo.getTipo() == Tipo.SUBTEMA) ? 1 : 0;
        return actual + contarSubtemas(nodo.getIzquierdo()) + contarSubtemas(nodo.getDerecho());
    }

    // ---------- Extra: ver la estructura completa como índice ----------

    public void mostrarEstructura() {
        if (raiz == null) {
            System.out.println("El índice está vacío.");
            return;
        }
        mostrarEstructura(raiz, 0);
    }

    private void mostrarEstructura(NodoIndice nodo, int nivel) {
        if (nodo == null) {
            return;
        }
        System.out.println("   ".repeat(nivel) + nodo.getTitulo() + " .... " + nodo.getPagina());
        mostrarEstructura(nodo.getIzquierdo(), nivel + 1);
        mostrarEstructura(nodo.getDerecho(), nivel + 1);
    }

    /** Carga el ejemplo del caso práctico. */
    public void cargarEjemplo() {
        raiz = null;
        agregarUnidad("Unidad II. Geometría", 100);
        agregarElemento("Unidad II. Geometría", "Tema 7 Repaso de ángulos", 101);
        agregarElemento("Unidad II. Geometría", "Tema 8 Circunferencia", 120);
        agregarElemento("Tema 7 Repaso de ángulos", "Subtema 7.1 Propiedades de ángulos", 102);
        agregarElemento("Tema 7 Repaso de ángulos", "Subtema 7.2 Triángulos notables", 110);
        agregarElemento("Tema 8 Circunferencia", "Subtema 8.1 Elementos de una circunferencia", 121);
    }

    public boolean estaVacio() {
        return raiz == null;
    }
}
