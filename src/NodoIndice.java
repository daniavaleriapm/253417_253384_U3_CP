/**
 * Entidad que proporciona la información: un elemento del índice
 * (unidad, tema o subtema) con su página. Es un nodo del árbol binario.
 */
public class NodoIndice {
    private String titulo;
    private int pagina;
    private Tipo tipo;
    private NodoIndice izquierdo;
    private NodoIndice derecho;

    public NodoIndice(String titulo, int pagina, Tipo tipo) {
        this.titulo = titulo;
        this.pagina = pagina;
        this.tipo = tipo;
    }

    public String getTitulo() { return titulo; }
    public int getPagina() { return pagina; }
    public Tipo getTipo() { return tipo; }
    public NodoIndice getIzquierdo() { return izquierdo; }
    public NodoIndice getDerecho() { return derecho; }
    public void setIzquierdo(NodoIndice izquierdo) { this.izquierdo = izquierdo; }
    public void setDerecho(NodoIndice derecho) { this.derecho = derecho; }

    @Override
    public String toString() {
        return tipo + ": " + titulo + " (pág. " + pagina + ")";
    }
}
