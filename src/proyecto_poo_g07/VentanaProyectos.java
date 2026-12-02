package proyecto_poo_g07;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaProyectos extends JFrame {
    public VentanaProyectos(GestionProyectos gestion) {
        initComponents();
        this.gestion = gestion;
        iniciar();
    }


    private GestionProyectos gestion;
    private Proyecto[] filas;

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
            print(gestion.registrarProyecto(leer()));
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
            print(gestion.modificarProyecto(filas[fila].getCodigo(), leer()));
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
            print(gestion.eliminarProyecto(filas[fila].getCodigo()));
            limpiar();
            actualizar();
        }
    }

    private void actualizar() {
        tabla.clearSelection();
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        filas = gestion.listarProyectos();
        for (int i = 0; i < filas.length; i++) {
            Proyecto dato = filas[i];
            modelo.addRow(new Object[]{dato.getCodigo(), dato.getNombre(), dato.getDireccion(),
                dato.getDistrito(), dato.getCantidadTorres(), dato.getCantidadPisos(), dato.getFechaEntrega()});
        }
    }

    private void cargar(Proyecto dato) {
        txtCodigo.setText(dato.getCodigo());
        txtNombre.setText(dato.getNombre());
        txtDireccion.setText(dato.getDireccion());
        txtDistrito.setText(dato.getDistrito());
        txtTorres.setText("" + dato.getCantidadTorres());
        txtPisos.setText("" + dato.getCantidadPisos());
        txtFecha.setText(dato.getFechaEntrega());
    }

    private Proyecto leer() {
        return new Proyecto(txtCodigo.getText().trim(), txtNombre.getText(), txtDireccion.getText(),
            txtDistrito.getText(), Integer.parseInt(txtTorres.getText()), Integer.parseInt(txtPisos.getText()),
            txtFecha.getText());
    }

    private void print(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    private void limpiar() {
        tabla.clearSelection();
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtDistrito.setText("");
        txtTorres.setText("");
        txtPisos.setText("");
        txtFecha.setText("");
    }

    private void unidades() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            print("Selecciona un proyecto.");
            return;
        }
        new VentanaUnidades(filas[fila]).setVisible(true);
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        campos = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblDistrito = new javax.swing.JLabel();
        txtDistrito = new javax.swing.JTextField();
        lblTorres = new javax.swing.JLabel();
        txtTorres = new javax.swing.JTextField();
        lblPisos = new javax.swing.JLabel();
        txtPisos = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        scroll = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        acciones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnUnidades = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Proyectos inmobiliarios");

        campos.setLayout(new java.awt.GridLayout(0, 4, 8, 5));

        lblCodigo.setText("Código");
        campos.add(lblCodigo);
        campos.add(txtCodigo);

        lblNombre.setText("Nombre");
        campos.add(lblNombre);
        campos.add(txtNombre);

        lblDireccion.setText("Dirección");
        campos.add(lblDireccion);
        campos.add(txtDireccion);

        lblDistrito.setText("Distrito");
        campos.add(lblDistrito);
        campos.add(txtDistrito);

        lblTorres.setText("Cantidad de torres");
        campos.add(lblTorres);
        campos.add(txtTorres);

        lblPisos.setText("Cantidad de pisos");
        campos.add(lblPisos);
        campos.add(txtPisos);

        lblFecha.setText("Fecha estimada");
        campos.add(lblFecha);
        campos.add(txtFecha);

        getContentPane().add(campos, java.awt.BorderLayout.NORTH);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Dirección", "Distrito", "Torres", "Pisos", "Entrega"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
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

        btnUnidades.setText("Ver unidades");
        btnUnidades.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUnidadesActionPerformed(evt);
            }
        });
        acciones.add(btnUnidades);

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
    private void btnUnidadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUnidadesActionPerformed
        unidades();
    }//GEN-LAST:event_btnUnidadesActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel acciones;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnUnidades;
    private javax.swing.JPanel campos;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblDistrito;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPisos;
    private javax.swing.JLabel lblTorres;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDistrito;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPisos;
    private javax.swing.JTextField txtTorres;
    // End of variables declaration//GEN-END:variables
}
