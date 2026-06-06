package modelo;

public class NodoLista {

    private Hoja hoja;
    private NodoLista siguiente;

    public NodoLista(Hoja hoja) {
        this.hoja = hoja;
    }

    public Hoja getHoja() {
        return hoja;
    }

    public NodoLista getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLista siguiente) {
        this.siguiente = siguiente;
    }
}
