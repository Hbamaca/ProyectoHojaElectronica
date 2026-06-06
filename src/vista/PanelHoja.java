package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import modelo.MatrizOrtogonal;
import modelo.Formula;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

public class PanelHoja extends JPanel {

    private JTable tabla;
    
    private int[] convertirReferencia(String ref) {

        ref = ref.toUpperCase();

        int columna = ref.charAt(0) - 'A';

        int fila =
                Integer.parseInt(ref.substring(1)) - 1;

        return new int[]{fila, columna};
    }
    
    private MatrizOrtogonal matriz;
    private DefaultTableModel modelo;

    public PanelHoja() {

        setLayout(new BorderLayout());

        String[] columnas = new String[21];

        for(int i=0;i<21;i++) {
            columnas[i] = String.valueOf((char)('A'+i));
        }

        modelo = new DefaultTableModel(columnas,20);

        tabla = new JTable(modelo);
        
        tabla.setRowHeight(25);

        matriz = new MatrizOrtogonal(20,20);

        add(new JScrollPane(tabla),BorderLayout.CENTER);

        tabla.getModel().addTableModelListener(new TableModelListener() {

            
            public void tableChanged(TableModelEvent e) {

                int fila = e.getFirstRow();
                int columna = e.getColumn();

                if(fila >= 0 && columna >= 0) {

                    Object valor =
                            tabla.getValueAt(fila, columna);

                    if(valor != null) {

                        matriz.getNodo(fila, columna)
                              .getCelda()
                              .setValor(valor.toString());

                        String texto = valor.toString();

                        if(texto.startsWith("=SUMA(")) {

                            try {

                                String contenido =
                                        texto.substring(6,
                                        texto.length()-1);

                                String[] partes =
                                        contenido.split(",");

                                int[] c1 =
                                        convertirReferencia(partes[0]);

                                int[] c2 =
                                        convertirReferencia(partes[1]);

                                String v1 =
                                        matriz.getNodo(c1[0], c1[1])
                                              .getCelda()
                                              .getValor();

                                String v2 =
                                        matriz.getNodo(c2[0], c2[1])
                                              .getCelda()
                                              .getValor();

                                double resultado =
                                        Formula.suma(
                                        Double.parseDouble(v1),
                                        Double.parseDouble(v2));

                                tabla.setValueAt(
                                        resultado,
                                        fila,
                                        columna);

                            } catch(Exception ex) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Error en formula");
                            }
                        }
                        
                        if(texto.startsWith("=MULT(")) {

                            try {

                                String contenido =
                                        texto.substring(6,
                                        texto.length()-1);

                                String[] partes =
                                        contenido.split(",");

                                int[] c1 =
                                        convertirReferencia(partes[0]);

                                int[] c2 =
                                        convertirReferencia(partes[1]);

                                String v1 =
                                        matriz.getNodo(c1[0], c1[1])
                                              .getCelda()
                                              .getValor();

                                String v2 =
                                        matriz.getNodo(c2[0], c2[1])
                                              .getCelda()
                                              .getValor();

                                double resultado =
                                        Formula.multiplicacion(
                                        Double.parseDouble(v1),
                                        Double.parseDouble(v2));

                                tabla.setValueAt(
                                        resultado,
                                        fila,
                                        columna);

                            } catch(Exception ex) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Error en formula");
                            }
                        }
                        
                        if(texto.startsWith("=RESTA(")) {

                            try {

                                String contenido =
                                        texto.substring(7,
                                        texto.length()-1);

                                String[] partes =
                                        contenido.split(",");

                                int[] c1 =
                                        convertirReferencia(partes[0]);

                                int[] c2 =
                                        convertirReferencia(partes[1]);

                                String v1 =
                                        matriz.getNodo(c1[0], c1[1])
                                              .getCelda()
                                              .getValor();

                                String v2 =
                                        matriz.getNodo(c2[0], c2[1])
                                              .getCelda()
                                              .getValor();

                                double resultado =
                                        Formula.resta(
                                        Double.parseDouble(v1),
                                        Double.parseDouble(v2));

                                tabla.setValueAt(
                                        resultado,
                                        fila,
                                        columna);

                            } catch(Exception ex) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Error en formula RESTA");
                            }
                        }
                        
                        if(texto.startsWith("=DIV(")) {

                            try {

                                String contenido =
                                        texto.substring(5,
                                        texto.length()-1);

                                String[] partes =
                                        contenido.split(",");

                                int[] c1 =
                                        convertirReferencia(partes[0]);

                                int[] c2 =
                                        convertirReferencia(partes[1]);

                                String v1 =
                                        matriz.getNodo(c1[0], c1[1])
                                              .getCelda()
                                              .getValor();

                                String v2 =
                                        matriz.getNodo(c2[0], c2[1])
                                              .getCelda()
                                              .getValor();

                                double numero2 =
                                        Double.parseDouble(v2);

                                if(numero2 == 0) {

                                    JOptionPane.showMessageDialog(
                                            null,
                                            "No se puede dividir entre cero");

                                    return;
                                }

                                double resultado =
                                        Formula.division(
                                        Double.parseDouble(v1),
                                        numero2);

                                tabla.setValueAt(
                                        resultado,
                                        fila,
                                        columna);

                            } catch(Exception ex) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Error en formula DIV");
                            }
                        }

                        System.out.println(
                                "Guardado en matriz: "
                                + valor.toString()
                        );
                    }
                }
            }
        });
    }

    public MatrizOrtogonal getMatriz() {
        return matriz;
    }

    public JTable getTabla() {
        return tabla;
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }
}