package modelo;

public class TablaHash {

    private String[] tabla;

    public TablaHash(int tamaño) {
        tabla = new String[tamaño];
    }

    public int hash(String dato) {

        int suma = 0;

        for(int i=0; i<dato.length(); i++) {
            suma += dato.charAt(i);
        }

        return suma % tabla.length;
    }

    public int insertar(String dato) {

        int indice = hash(dato);

        while(tabla[indice] != null) {
            indice = (indice + 1) % tabla.length;
        }

        tabla[indice] = dato;

        return indice;
    }

    public String[] getTabla() {
        return tabla;
    }
}