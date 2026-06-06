package modelo;

public class NodoOrtogonal {

    private int fila;
    private int columna;

    private Celda celda;

    private NodoOrtogonal arriba;
    private NodoOrtogonal abajo;
    private NodoOrtogonal izquierda;
    private NodoOrtogonal derecha;

    public NodoOrtogonal(int fila, int columna) {

        this.fila = fila;
        this.columna = columna;

        celda = new Celda();
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public Celda getCelda() {
        return celda;
    }

    public NodoOrtogonal getArriba() {
        return arriba;
    }

    public void setArriba(NodoOrtogonal arriba) {
        this.arriba = arriba;
    }

    public NodoOrtogonal getAbajo() {
        return abajo;
    }

    public void setAbajo(NodoOrtogonal abajo) {
        this.abajo = abajo;
    }

    public NodoOrtogonal getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(NodoOrtogonal izquierda) {
        this.izquierda = izquierda;
    }

    public NodoOrtogonal getDerecha() {
        return derecha;
    }

    public void setDerecha(NodoOrtogonal derecha) {
        this.derecha = derecha;
    }
}