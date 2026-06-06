package modelo;

public class MatrizOrtogonal {

    private NodoOrtogonal[][] matriz;

    public MatrizOrtogonal(int filas, int columnas) {

        matriz = new NodoOrtogonal[filas][columnas];

        crearNodos();
        enlazarNodos();
    }

    private void crearNodos() {

        for(int i=0;i<matriz.length;i++) {

            for(int j=0;j<matriz[0].length;j++) {

                matriz[i][j] =
                        new NodoOrtogonal(i,j);
            }
        }
    }

    private void enlazarNodos() {

        for(int i=0;i<matriz.length;i++) {

            for(int j=0;j<matriz[0].length;j++) {

                if(i>0)
                    matriz[i][j].setArriba(matriz[i-1][j]);

                if(i<matriz.length-1)
                    matriz[i][j].setAbajo(matriz[i+1][j]);

                if(j>0)
                    matriz[i][j].setIzquierda(matriz[i][j-1]);

                if(j<matriz[0].length-1)
                    matriz[i][j].setDerecha(matriz[i][j+1]);
            }
        }
    }

    public NodoOrtogonal getNodo(int fila,int columna) {

        return matriz[fila][columna];
    }
}