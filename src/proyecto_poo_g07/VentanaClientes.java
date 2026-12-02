package proyecto_poo_g07;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaClientes extends JFrame {
    public VentanaClientes(GestionClientes gestion) {
        initComponents();
        this.gestion = gestion;
        iniciar();
    }


    private GestionClientes gestion;
    private Cliente[] filas;

    private void iniciar() {
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                cargar(filas[tabla.getSelectedRow()]);
            }
        });
        actualizar();
    }

    private void registrar() {
        try {
            print(gestion.registrarCliente(leer()));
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
            print(gestion.modificarCliente(filas[fila].getDni(), leer()));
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
            print(gestion.eliminarCliente(filas[fila].getDni()));
            limpiar();
            actualizar();
        }
    }

    private void actualizar() {
        tabla.clearSelection();
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        filas = gestion.listarClientes();
        for (int i = 0; i < filas.length; i++) {
            Cliente dato = filas[i];
            modelo.addRow(new Object[]{dato.getDni(), dato.getNombres(), dato.getApellidos(),
                dato.getTelefono(), dato.getCorreo(), dato.getModalidad().getNombre()});
        }
    }

    private void cargar(Cliente dato) {
        txtDni.setText(dato.getDni());
        txtNombres.setText(dato.getNombres());
        txtApellidos.setText(dato.getApellidos());
        txtConyuge.setText(dato.getDatosConyuge());
        txtTelefono.setText(dato.getTelefono());
        txtCorreo.setText(dato.getCorreo());
        txtIngreso.setText("" + dato.getIngresoMensual());
        cmbCivil.setSelectedItem(dato.getEstadoCivil());
        cmbCompra.setSelectedItem(dato.getModalidad().getNombre());
    }

    private Cliente leer() {
        String compra = cmbCompra.getSelectedItem().toString();
        ModalidadCompra modalidad = new Contado();
        if (compra.equals("Crédito Hipotecario")) {
            modalidad = new Hipotecario();
        }
        if (compra.equals("Crédito Mivivienda")) {
            modalidad = new Mivivienda();
        }
        return new Cliente(txtDni.getText(), txtNombres.getText(), txtApellidos.getText(),
            cmbCivil.getSelectedItem().toString(), txtConyuge.getText(), txtTelefono.getText(),
            txtCorreo.getText(), Double.parseDouble(txtIngreso.getText()), modalidad);
    }

    private void print(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    private void limpiar() {
        tabla.clearSelection();
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtConyuge.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtIngreso.setText("");
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        campos = new javax.swing.JPanel();
        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblConyuge = new javax.swing.JLabel();
        txtConyuge = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblIngreso = new javax.swing.JLabel();
        txtIngreso = new javax.swing.JTextField();
        lblCivil = new javax.swing.JLabel();
        cmbCivil = new javax.swing.JComboBox();
        lblCompra = new javax.swing.JLabel();
        cmbCompra = new javax.swing.JComboBox();
        scroll = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        acciones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de clientes");

        campos.setLayout(new java.awt.GridLayout(0, 4, 8, 5));

        lblDni.setText("DNI");
        campos.add(lblDni);
        campos.add(txtDni);

        lblNombres.setText("Nombres");
        campos.add(lblNombres);
        campos.add(txtNombres);

        lblApellidos.setText("Apellidos");
        campos.add(lblApellidos);
        campos.add(txtApellidos);

        lblConyuge.setText("Datos del cónyuge");
        campos.add(lblConyuge);
        campos.add(txtConyuge);

        lblTelefono.setText("Teléfono");
        campos.add(lblTelefono);
        campos.add(txtTelefono);

        lblCorreo.setText("Correo");
        campos.add(lblCorreo);
        campos.add(txtCorreo);

        lblIngreso.setText("Ingreso familiar");
        campos.add(lblIngreso);
        campos.add(txtIngreso);

        lblCivil.setText("Estado civil");
        campos.add(lblCivil);

        cmbCivil.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Soltero", "Casado", "Divorciado", "Viudo" }));
        campos.add(cmbCivil);

        lblCompra.setText("Compra");
        campos.add(lblCompra);

        cmbCompra.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Contado", "Crédito Hipotecario", "Crédito Mivivienda" }));
        campos.add(cmbCompra);

        getContentPane().add(campos, java.awt.BorderLayout.NORTH);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Modalidad"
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
    private javax.swing.JComboBox cmbCivil;
    private javax.swing.JComboBox cmbCompra;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCivil;
    private javax.swing.JLabel lblCompra;
    private javax.swing.JLabel lblConyuge;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblIngreso;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtConyuge;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtIngreso;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
