package vista;



import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

import modelo.TablaHash;

public class VentanaHash extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    
    private JTextField txtDato;
    private JButton btnInsertar;
    private TablaHash hash;
    

    public VentanaHash() {

        setTitle("Tabla Hash");

        setSize(600,400);

        setLocationRelativeTo(null);
        
        hash = new TablaHash(50);

        String[] columnas = {
                "Dato",
                "Indice Hash"
        };

        modelo =
                new DefaultTableModel(
                        columnas,
                        0);

        tabla =
                new JTable(modelo);
        
        JPanel superior = new JPanel();

        txtDato = new JTextField(15);

        btnInsertar = new JButton("Insertar");

        superior.add(new JLabel("Dato:"));

        superior.add(txtDato);

        superior.add(btnInsertar);

        add(superior, BorderLayout.NORTH);
        

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        
        agregarFila("Juan",5);
        agregarFila("Pedro",12);
        agregarFila("Maria",8);
        
        btnInsertar.addActionListener(e -> {

            String dato =
                    txtDato.getText();

            if(!dato.isEmpty()) {

                int indice =
                        hash.insertar(dato);

                agregarFila(
                        dato,
                        indice);

                txtDato.setText("");
            }
        });
    }
    
    
    
    
    public void agregarFila(
            String dato,
            int indice) {

        modelo.addRow(
                new Object[]{
                        dato,
                        indice
                       
                });
    }
   
}
