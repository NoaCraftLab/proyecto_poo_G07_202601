package proyecto_poo_g07;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaEmpleados extends JFrame {
    public VentanaEmpleados(GestionEmpleados gestion) {
        initComponents();
        this.gestion = gestion;
        iniciar();
    }


    private GestionEmpleados gestion;
    private Empleado[] filas;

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
            print(gestion.registrarEmpleado(leer()));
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
            print(gestion.modificarEmpleado(filas[fila].getDni(), leer(filas[fila].getContrasena())));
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
            print(gestion.eliminarEmpleado(filas[fila].getDni()));
            limpiar();
            actualizar();
        }
    }

    private void actualizar() {
        tabla.clearSelection();
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        filas = gestion.listarEmpleados();
        for (int i = 0; i < filas.length; i++) {
            Empleado dato = filas[i];
            String cip = "";
            String proyecto = "";
            if (dato instanceof IngenieroResidente) {
                IngenieroResidente ingeniero = (IngenieroResidente) dato;
                cip = ingeniero.getCip();
                proyecto = ingeniero.getCodigoProyectoAsignado();
            }
            modelo.addRow(new Object[]{dato.getDni(), dato.getNombres(), dato.getApellidos(),
                dato.getUsuario(), dato.getRol(), cip, proyecto});
        }
    }

    private void cargar(Empleado dato) {
        txtDni.setText(dato.getDni());
        txtNombres.setText(dato.getNombres());
        txtApellidos.setText(dato.getApellidos());
        txtUsuario.setText(dato.getUsuario());
        txtClave.setText("");
        cmbRol.setSelectedItem(dato.getRol());
        txtCip.setText("");
        txtProyecto.setText("");
        if (dato instanceof IngenieroResidente) {
            IngenieroResidente ingeniero = (IngenieroResidente) dato;
            txtCip.setText(ingeniero.getCip());
            txtProyecto.setText(ingeniero.getCodigoProyectoAsignado());
        }
    }

    private Empleado leer() {
        return leer("");
    }

    private Empleado leer(String claveAnterior) {
        String clave = new String(txtClave.getPassword());
        if (clave.isEmpty()) clave = claveAnterior;
        String rol = cmbRol.getSelectedItem().toString();
        if (rol.equals("Ingeniero Residente")) {
            return new IngenieroResidente(txtDni.getText().trim(), txtNombres.getText(),
                txtApellidos.getText(), txtUsuario.getText().trim(), clave,
                txtCip.getText(), txtProyecto.getText());
        }
        return new Empleado(txtDni.getText().trim(), txtNombres.getText(),
            txtApellidos.getText(), txtUsuario.getText().trim(), clave, rol);
    }

    private void print(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    private void limpiar() {
        tabla.clearSelection();
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtClave.setText("");
        txtCip.setText("");
        txtProyecto.setText("");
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
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        txtClave = new javax.swing.JPasswordField();
        lblRol = new javax.swing.JLabel();
        cmbRol = new javax.swing.JComboBox();
        lblCip = new javax.swing.JLabel();
        txtCip = new javax.swing.JTextField();
        lblProyecto = new javax.swing.JLabel();
        txtProyecto = new javax.swing.JTextField();
        scroll = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        acciones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de empleados");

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

        lblUsuario.setText("Usuario");
        campos.add(lblUsuario);
        campos.add(txtUsuario);

        lblClave.setText("Contraseña");
        campos.add(lblClave);
        campos.add(txtClave);

        lblRol.setText("Rol");
        campos.add(lblRol);

        cmbRol.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Administrador", "Asesor Inmobiliario", "Ingeniero Residente" }));
        campos.add(cmbRol);

        lblCip.setText("CIP");
        campos.add(lblCip);
        campos.add(txtCip);

        lblProyecto.setText("Proyecto");
        campos.add(lblProyecto);
        campos.add(txtProyecto);

        getContentPane().add(campos, java.awt.BorderLayout.NORTH);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP", "Proyecto"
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
    private javax.swing.JComboBox cmbRol;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCip;
    private javax.swing.JLabel lblClave;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCip;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtProyecto;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
