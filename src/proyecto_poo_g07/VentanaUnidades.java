package proyecto_poo_g07;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaUnidades extends JFrame {
    public VentanaUnidades(Proyecto proyecto) {
        initComponents();
        this.proyecto = proyecto;
        gestion = proyecto.getUnidades();
        iniciar();
        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(JTable origen, Object valor,
                    boolean seleccionado, boolean foco, int fila, int columna) {
                java.awt.Component celda = super.getTableCellRendererComponent(
                        origen, valor, seleccionado, foco, fila, columna);
                if (!seleccionado) {
                    String estado = origen.getValueAt(fila, 4).toString();
                    java.awt.Color color = new java.awt.Color(230, 247, 235);
                    if (estado.equals("Separada")) color = new java.awt.Color(255, 244, 207);
                    if (estado.equals("Vendida")) color = new java.awt.Color(215, 233, 251);
                    if (estado.equals("Entregada")) color = new java.awt.Color(235, 225, 249);
                    celda.setBackground(color);
                }
                return celda;
            }
        });
        tabla.setAutoCreateRowSorter(true);
    }


    private GestionUnidades gestion;
    private UnidadInmobiliaria[] filas;

    private void iniciar() {
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                cargar(filas[tabla.convertRowIndexToModel(tabla.getSelectedRow())]);
            }
        });
        actualizar();
    }

    private void registrar() {
        try {
            print(gestion.registrarUnidadInmobiliaria(leer()));
            actualizar();
        } catch (IllegalArgumentException error) {
            print(error.getMessage());
        }
    }

    private void modificar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            print("Selecciona una fila.");
            return;
        }
        try {
            print(gestion.modificarUnidadInmobiliaria(filas[tabla.convertRowIndexToModel(fila)].getCodigo(), leer()));
            actualizar();
        } catch (IllegalArgumentException error) {
            print(error.getMessage());
        }
    }

    private void eliminar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            print("Selecciona una fila.");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar el registro seleccionado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            print(gestion.eliminarUnidadInmobiliaria(filas[tabla.convertRowIndexToModel(fila)].getCodigo()));
            limpiar();
            actualizar();
        }
    }

    private void actualizar() {
        tabla.clearSelection();
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        filas = gestion.listarUnidades();
        for (int i = 0; i < filas.length; i++) {
            UnidadInmobiliaria dato = filas[i];
            String tipo = "Flat";
            if (dato instanceof Duplex) {
                tipo = "Duplex";
            }
            if (dato instanceof Penthouse) {
                tipo = "Penthouse";
            }
            modelo.addRow(new Object[]{dato.getCodigo(), dato.getTorre(), dato.getPiso(),
                tipo, dato.getEstado(), dato.calcularPrecio()});
        }
    }

    private void cargar(UnidadInmobiliaria dato) {
        txtCodigo.setText(dato.getCodigo());
        txtTorre.setText(dato.getTorre());
        txtPiso.setText("" + dato.getPiso());
        txtTechada.setText("" + dato.getAreaTechada());
        txtLibre.setText("" + dato.getAreaLibre());
        txtDormitorios.setText("" + dato.getDormitorios());
        txtPrecio.setText("" + dato.getPrecioBasePorMetroCuadrado());
        cmbVista.setSelectedItem(dato.getVista());
        if (dato instanceof Duplex) {
            cmbTipo.setSelectedItem("Duplex");
        } else if (dato instanceof Penthouse) {
            cmbTipo.setSelectedItem("Penthouse");
        } else {
            cmbTipo.setSelectedItem("Flat");
        }
    }

    private UnidadInmobiliaria leer() {
        String codigo = txtCodigo.getText().trim();
        String torre = txtTorre.getText();
        int piso = Integer.parseInt(txtPiso.getText());
        if (piso > proyecto.getCantidadPisos()) {
            throw new IllegalArgumentException("El piso excede los pisos registrados para el proyecto.");
        }
        double techada = Double.parseDouble(txtTechada.getText());
        double libre = Double.parseDouble(txtLibre.getText());
        int dormitorios = Integer.parseInt(txtDormitorios.getText());
        double precio = Double.parseDouble(txtPrecio.getText());
        String vista = cmbVista.getSelectedItem().toString();
        String tipo = cmbTipo.getSelectedItem().toString();

        if (tipo.equals("Duplex")) {
            return new Duplex(codigo, torre, piso, techada, libre, dormitorios, vista, precio);
        }
        if (tipo.equals("Penthouse")) {
            return new Penthouse(codigo, torre, piso, techada, libre, dormitorios, vista, precio);
        }
        return new Flat(codigo, torre, piso, techada, libre, dormitorios, vista, precio);
    }

    private void print(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    private Proyecto proyecto;
    private void limpiar() {
        tabla.clearSelection();
        txtCodigo.setText("");
        txtTorre.setText("");
        txtPiso.setText("");
        txtTechada.setText("");
        txtLibre.setText("");
        txtDormitorios.setText("");
        txtPrecio.setText("");
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        campos = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblTorre = new javax.swing.JLabel();
        txtTorre = new javax.swing.JTextField();
        lblPiso = new javax.swing.JLabel();
        txtPiso = new javax.swing.JTextField();
        lblTechada = new javax.swing.JLabel();
        txtTechada = new javax.swing.JTextField();
        lblLibre = new javax.swing.JLabel();
        txtLibre = new javax.swing.JTextField();
        lblDormitorios = new javax.swing.JLabel();
        txtDormitorios = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblVista = new javax.swing.JLabel();
        cmbVista = new javax.swing.JComboBox();
        lblTipo = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox();
        scroll = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        acciones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Unidades inmobiliarias");

        campos.setLayout(new java.awt.GridLayout(0, 4, 8, 5));

        lblCodigo.setText("Código");
        campos.add(lblCodigo);
        campos.add(txtCodigo);

        lblTorre.setText("Torre");
        campos.add(lblTorre);
        campos.add(txtTorre);

        lblPiso.setText("Piso");
        campos.add(lblPiso);
        campos.add(txtPiso);

        lblTechada.setText("Área techada");
        campos.add(lblTechada);
        campos.add(txtTechada);

        lblLibre.setText("Área libre");
        campos.add(lblLibre);
        campos.add(txtLibre);

        lblDormitorios.setText("Dormitorios");
        campos.add(lblDormitorios);
        campos.add(txtDormitorios);

        lblPrecio.setText("S/ por m²");
        campos.add(lblPrecio);
        campos.add(txtPrecio);

        lblVista.setText("Vista");
        campos.add(lblVista);

        cmbVista.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Exterior", "Interior" }));
        campos.add(cmbVista);

        lblTipo.setText("Tipo");
        campos.add(lblTipo);

        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Flat", "Duplex", "Penthouse" }));
        campos.add(cmbTipo);

        getContentPane().add(campos, java.awt.BorderLayout.NORTH);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Torre", "Piso", "Tipo", "Estado", "Precio"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scroll.setViewportView(tabla);

        getContentPane().add(scroll, java.awt.BorderLayout.CENTER);

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        acciones.add(btnRegistrar);

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        acciones.add(btnModificar);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        acciones.add(btnEliminar);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        acciones.add(btnLimpiar);

        getContentPane().add(acciones, java.awt.BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed
    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        modificar();
    }//GEN-LAST:event_btnModificarActionPerformed
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        eliminar();
    }//GEN-LAST:event_btnEliminarActionPerformed
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel acciones;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JPanel campos;
    private javax.swing.JComboBox cmbTipo;
    private javax.swing.JComboBox cmbVista;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDormitorios;
    private javax.swing.JLabel lblLibre;
    private javax.swing.JLabel lblPiso;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTechada;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTorre;
    private javax.swing.JLabel lblVista;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDormitorios;
    private javax.swing.JTextField txtLibre;
    private javax.swing.JTextField txtPiso;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtTechada;
    private javax.swing.JTextField txtTorre;
    // End of variables declaration//GEN-END:variables
}
