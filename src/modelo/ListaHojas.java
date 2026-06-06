package modelo;

public class ListaHojas {

    private NodoLista primero;

    public void agregar(Hoja hoja) {

        NodoLista nuevo =
                new NodoLista(hoja);

        if(primero == null) {

            primero = nuevo;
            return;
        }

        NodoLista aux = primero;

        while(aux.getSiguiente()!=null) {

            aux = aux.getSiguiente();
        }

        aux.setSiguiente(nuevo);
    }
}