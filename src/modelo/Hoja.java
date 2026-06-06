package modelo;

public class Hoja {

    private String nombre;
    private MatrizOrtogonal matriz;

    public Hoja(String nombre) {

        this.nombre = nombre;

        matriz =
                new MatrizOrtogonal(20,20);
    }

    public String getNombre() {
        return nombre;
    }

    public MatrizOrtogonal getMatriz() {
        return matriz;
    }
}