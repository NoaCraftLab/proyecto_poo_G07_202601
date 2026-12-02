package proyecto_poo_g07;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Jframe extends JFrame {
    private GestionEmpleados empleados = new GestionEmpleados(100);
    private GestionProyectos proyectos = new GestionProyectos(50);
    private GestionClientes clientes = new GestionClientes(200);
    private VentanaOperaciones operaciones;
    private Empleado sesion;

    public Jframe() {
        initComponents();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        empleados.registrarEmpleado(new Empleado(
            "00000001", "Administrador", "G07", "admin", "admin123", "Administrador"));
        operaciones = new VentanaOperaciones(this, proyectos, clientes);
        actualizarMenu();
        tabla.setPreferredScrollableViewportSize(new java.awt.Dimension(760, 120));
        pack();
        setLocationRelativeTo(null);
    }

    private void actualizarMenu() {
        String rol = "";
        if (sesion != null) rol = sesion.getRol();
        boolean admin = rol.equals("Administrador");
        boolean asesor = rol.equals("Asesor Inmobiliario");
        boolean ingeniero = rol.equals("Ingeniero Residente");
        btnEmpleados.setVisible(admin);
        btnProyectos.setVisible(admin);
        btnCatalogo.setVisible(admin);
        btnReportes.setVisible(admin);
        btnClientes.setVisible(asesor);
        btnVentas.setVisible(asesor);
        btnObra.setVisible(ingeniero);
        btnSesion.setText(sesion == null ? "Iniciar sesión" : "Cerrar sesión");
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        if (sesion == null) modelo.addRow(new Object[]{"Inicia sesión para acceder a tu menú."});
        else modelo.addRow(new Object[]{sesion.getNombres() + " · " + rol});
    }

    private void sesion() {
        if (sesion != null) {
            for (java.awt.Window ventana : getOwnedWindows()) ventana.dispose();
            // Los formularios de gestión son ventanas independientes.
            for (java.awt.Window ventana : java.awt.Window.getWindows()) {
                if (ventana != this && ventana instanceof JFrame) ventana.dispose();
            }
            sesion = null;
            actualizarMenu();
            return;
        }

        JTextField usuario = new JTextField(15);
        JPasswordField clave = new JPasswordField(15);
        JPanel formulario = new JPanel(new GridLayout(0, 2, 6, 5));
        formulario.add(new JLabel("Usuario"));
        formulario.add(usuario);
        formulario.add(new JLabel("Contraseña"));
        formulario.add(clave);
        int opcion = JOptionPane.showConfirmDialog(this, formulario, "Iniciar sesión",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcion != JOptionPane.OK_OPTION) return;

        String ingresada = new String(clave.getPassword());
        for (Empleado empleado : empleados.listarEmpleados()) {
            if (empleado.getUsuario().trim().equalsIgnoreCase(usuario.getText().trim())
                    && empleado.getContrasena().equals(ingresada)) {
                sesion = empleado;
                actualizarMenu();
                return;
            }
        }
        print("Acceso denegado. Revisa el usuario y la contraseña.");
    }

    private void empleados() {
        if (autorizar("Administrador")) new VentanaEmpleados(empleados).setVisible(true);
    }

    private void proyectos() {
        if (autorizar("Administrador")) new VentanaProyectos(proyectos).setVisible(true);
    }

    private void clientes() {
        if (autorizar("Asesor Inmobiliario")) new VentanaClientes(clientes).setVisible(true);
    }

    private void catalogo() {
        if (autorizar("Administrador")) {
            try { operaciones.catalogo(); }
            catch (IllegalArgumentException error) { print(error.getMessage()); }
        }
    }

    private void ventas() {
        if (autorizar("Asesor Inmobiliario")) {
            try { operaciones.ventas(sesion); }
            catch (IllegalArgumentException error) { print(error.getMessage()); }
        }
    }

    private void obra() {
        if (autorizar("Ingeniero Residente") && sesion instanceof IngenieroResidente) {
            try { operaciones.obra((IngenieroResidente) sesion); }
            catch (IllegalArgumentException error) { print(error.getMessage()); }
        }
    }

    private void reportes() {
        if (autorizar("Administrador")) {
            try { operaciones.reportes(); }
            catch (IllegalArgumentException error) { print(error.getMessage()); }
        }
    }

    private boolean autorizar(String rol) {
        if (sesion != null && sesion.getRol().equals(rol)) return true;
        print("Esta operación no está habilitada para tu rol.");
        return false;
    }

    private void print(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        campos = new javax.swing.JPanel();
        scroll = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        acciones = new javax.swing.JPanel();
        btnEmpleados = new javax.swing.JButton();
        btnProyectos = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnSesion = new javax.swing.JButton();
        btnCatalogo = new javax.swing.JButton();
        btnVentas = new javax.swing.JButton();
        btnObra = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Constructora G07");

        campos.setLayout(new java.awt.GridLayout(0, 4, 8, 5));
        getContentPane().add(campos, java.awt.BorderLayout.NORTH);

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Módulos disponibles"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scroll.setViewportView(tabla);

        getContentPane().add(scroll, java.awt.BorderLayout.CENTER);

        btnEmpleados.setText("Empleados");
        btnEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmpleadosActionPerformed(evt);
            }
        });
        acciones.add(btnEmpleados);

        btnProyectos.setText("Proyectos");
        btnProyectos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProyectosActionPerformed(evt);
            }
        });
        acciones.add(btnProyectos);

        btnClientes.setText("Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });
        acciones.add(btnClientes);

        btnSesion.setText("Iniciar sesión");
        btnSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSesionActionPerformed(evt);
            }
        });
        acciones.add(btnSesion);

        btnCatalogo.setText("Adicionales y paquetes");
        btnCatalogo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCatalogoActionPerformed(evt);
            }
        });
        acciones.add(btnCatalogo);

        btnVentas.setText("Ventas y pagos");
        btnVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVentasActionPerformed(evt);
            }
        });
        acciones.add(btnVentas);

        btnObra.setText("Obra y garantías");
        btnObra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObraActionPerformed(evt);
            }
        });
        acciones.add(btnObra);

        btnReportes.setText("Reportes");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });
        acciones.add(btnReportes);

        getContentPane().add(acciones, java.awt.BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpleadosActionPerformed
        empleados();
    }//GEN-LAST:event_btnEmpleadosActionPerformed
    private void btnProyectosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProyectosActionPerformed
        proyectos();
    }//GEN-LAST:event_btnProyectosActionPerformed
    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        clientes();
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSesionActionPerformed
        sesion();
    }//GEN-LAST:event_btnSesionActionPerformed

    private void btnCatalogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCatalogoActionPerformed
        catalogo();
    }//GEN-LAST:event_btnCatalogoActionPerformed

    private void btnVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVentasActionPerformed
        ventas();
    }//GEN-LAST:event_btnVentasActionPerformed

    private void btnObraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObraActionPerformed
        obra();
    }//GEN-LAST:event_btnObraActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        reportes();
    }//GEN-LAST:event_btnReportesActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel acciones;
    private javax.swing.JButton btnCatalogo;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEmpleados;
    private javax.swing.JButton btnObra;
    private javax.swing.JButton btnProyectos;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnSesion;
    private javax.swing.JButton btnVentas;
    private javax.swing.JPanel campos;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tabla;
    // End of variables declaration//GEN-END:variables
}
