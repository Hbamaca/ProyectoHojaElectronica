package vista;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.io.File;
import java.io.PrintWriter;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JPanel;

public class VentanaPrincipal extends JFrame {

    private JTabbedPane tabs;
    private JLabel lblCelda;
    private JTextField txtFormula;

    public VentanaPrincipal() {

        setTitle("Hoja Electronica");

        setSize(1000,600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        tabs = new JTabbedPane();
        
        lblCelda = new JLabel("Celda actual: ");
        
        txtFormula = new JTextField();
        
        txtFormula.addActionListener(e -> {

            PanelHoja hoja =
                (PanelHoja) tabs.getSelectedComponent();

            int fila =
                hoja.getTabla().getSelectedRow();

            int columna =
                hoja.getTabla().getSelectedColumn();

            if(fila >= 0 && columna >= 0) {

                hoja.getTabla().setValueAt(
                    txtFormula.getText(),
                    fila,
                    columna);
            }
        });
        
        JPanel panelSuperior = new JPanel(
                new BorderLayout());

        panelSuperior.add(
                new JLabel("Formula: "),
                BorderLayout.WEST);

        panelSuperior.add(
                txtFormula,
                BorderLayout.CENTER);
        
        JMenuBar barra = new JMenuBar();

        JMenu archivo = new JMenu("Archivo");

        JMenuItem nuevaHoja =
                new JMenuItem("Nueva Hoja");
        
        JMenuItem tablaHash =
                new JMenuItem("Tabla Hash");
        
        JMenuItem guardar =
                new JMenuItem("Guardar");
        
        JMenuItem abrir =
                new JMenuItem("Abrir");
        
        JMenuItem renombrar =
                new JMenuItem("Renombrar Hoja");
        
        JMenuItem eliminar =
                new JMenuItem("Eliminar Hoja");
        
        

        archivo.add(nuevaHoja);
        archivo.add(tablaHash);
        archivo.add(guardar);
        archivo.add(abrir);
        archivo.add(renombrar);
        archivo.add(eliminar);
        

        barra.add(archivo);

        setJMenuBar(barra);
        

        nuevaHoja.addActionListener(e -> {

            int numero = tabs.getTabCount() + 1;

            agregarHoja("Hoja" + numero);

        });
        
        tablaHash.addActionListener(e -> {

            VentanaHash ventana =
                    new VentanaHash();

            ventana.setVisible(true);

        });
        
        guardar.addActionListener(e -> {

            JFileChooser chooser =
                    new JFileChooser();

            if(chooser.showSaveDialog(null)
                    == JFileChooser.APPROVE_OPTION) {

                guardarArchivo(
                        chooser.getSelectedFile());
            }
        });
        
        abrir.addActionListener(e -> {

            JFileChooser chooser =
                    new JFileChooser();

            if(chooser.showOpenDialog(null)
                    == JFileChooser.APPROVE_OPTION) {

                abrirArchivo(
                        chooser.getSelectedFile());
            }
        });
        
        renombrar.addActionListener(e -> {

            int indice =
                    tabs.getSelectedIndex();

            if(indice >= 0) {

                String nombre =
                        JOptionPane.showInputDialog(
                                this,
                                "Nuevo nombre de la hoja:");

                if(nombre != null &&
                   !nombre.trim().isEmpty()) {

                    tabs.setTitleAt(
                            indice,
                            nombre);
                }
            }
        });
        
        
        eliminar.addActionListener(e -> {

            int indice =
                    tabs.getSelectedIndex();

            if(indice >= 0) {

                int respuesta =
                        JOptionPane.showConfirmDialog(
                                this,
                                "¿Desea eliminar la hoja?",
                                "Confirmar",
                                JOptionPane.YES_NO_OPTION);

                if(respuesta ==
                        JOptionPane.YES_OPTION) {

                    tabs.remove(indice);
                }
            }
        });
        

        setLayout(new BorderLayout());

        add(panelSuperior,
        	    BorderLayout.NORTH);

        	add(tabs,
        	    BorderLayout.CENTER);

        	add(lblCelda,
        	    BorderLayout.SOUTH);
        	
        agregarHoja("Hoja1");
    }

    public void agregarHoja(String nombre) {

        PanelHoja hoja = new PanelHoja();

        hoja.getTabla().getSelectionModel()
            .addListSelectionListener(e -> {

            int fila =
                hoja.getTabla().getSelectedRow();

            int columna =
                hoja.getTabla().getSelectedColumn();

            if(fila >= 0 && columna >= 0) {

                String letra =
                    String.valueOf(
                        (char)('A' + columna));

                lblCelda.setText(
                    "Celda actual: "
                    + letra
                    + (fila + 1));

                Object valor =
                    hoja.getTabla()
                        .getValueAt(
                            fila,
                            columna);

                if(valor != null) {

                    txtFormula.setText(
                            valor.toString());

                } else {

                    txtFormula.setText("");
                }
            }
        });

        tabs.addTab(nombre, hoja);
    }
    private void guardarArchivo(File archivo) {

        try {

            PanelHoja hoja =
                    (PanelHoja) tabs.getSelectedComponent();

            JTable tabla =
                    hoja.getTabla();

            PrintWriter pw =
                    new PrintWriter(archivo);

            for(int fila = 0;
                fila < tabla.getRowCount();
                fila++) {

                for(int col = 0;
                    col < tabla.getColumnCount();
                    col++) {

                    Object valor =
                            tabla.getValueAt(fila, col);

                    if(valor == null)
                        valor = "";

                    pw.print(valor);

                    if(col <
                       tabla.getColumnCount()-1) {

                        pw.print(",");
                    }
                }

                pw.println();
            }

            pw.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Archivo guardado correctamente");

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    }
    
    private void abrirArchivo(File archivo) {

        try {

            PanelHoja hoja =
                    (PanelHoja) tabs.getSelectedComponent();

            JTable tabla =
                    hoja.getTabla();

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(archivo));

            String linea;

            int fila = 0;

            while((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                for(int col = 0;
                    col < datos.length;
                    col++) {

                    tabla.setValueAt(
                            datos[col],
                            fila,
                            col);
                }

                fila++;
            }

            br.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Archivo cargado correctamente");

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    }
}