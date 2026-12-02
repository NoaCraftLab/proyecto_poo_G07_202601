package proyecto_poo_g07;

import java.awt.GridLayout;
import java.time.LocalDate;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentanaOperaciones {
    private Jframe padre;
    private GestionProyectos proyectos;
    private GestionClientes clientes;
    private Catalogo catalogo = new Catalogo();
    private GestionVentas ventas = new GestionVentas();
    private GestionObra obra = new GestionObra();
    private Reportes reportes = new Reportes();
    private LocalDate hoy;

    public VentanaOperaciones(Jframe padre, GestionProyectos proyectos, GestionClientes clientes) {
        this.padre = padre;
        this.proyectos = proyectos;
        this.clientes = clientes;
    }

    public void catalogo() {
        int accion = opcion("Catálogo", "Listar", "Registrar adicional", "Modificar adicional",
                "Eliminar adicional", "Registrar paquete", "Modificar paquete", "Eliminar paquete");
        if (accion < 0) return;
        if (accion == 0) {
            DefaultTableModel modelo = tabla("Proyecto", "Tipo", "Código o nombre", "Detalle", "Precio", "Stock");
            for (Adicional a : catalogo.listarAdicionales())
                modelo.addRow(new Object[]{a.proyecto.getCodigo(), "Adicional", a.codigo, a.nombre, a.precio, a.stock});
            for (Paquete p : catalogo.listarPaquetes())
                modelo.addRow(new Object[]{p.proyecto.getCodigo(), "Paquete", p.nombre, p.detalle(), p.precio, ""});
            mostrarTabla("Catálogo", modelo);
            return;
        }
        String[] datos;
        if (accion == 3 || accion == 6) {
            datos = formulario("Eliminar del catálogo", "Código de proyecto", "Código de adicional o nombre de paquete");
            if (datos == null) return;
            if (accion == 3) catalogo.eliminarAdicional(buscarProyecto(datos[0]), datos[1]);
            else catalogo.eliminarPaquete(buscarProyecto(datos[0]), datos[1]);
        } else if (accion == 1 || accion == 2) {
            datos = formulario("Adicional", "Código de proyecto", "Código", "Nombre", "Precio", "Stock disponible");
            if (datos == null) return;
            catalogo.guardarAdicional(buscarProyecto(datos[0]), datos[1], datos[2], decimal(datos[3]),
                    entero(datos[4]), accion == 2);
        } else {
            datos = formulario("Paquete", "Código de proyecto", "Nombre", "Contenido (A1:2,A2:1)", "Precio promocional");
            if (datos == null) return;
            String[] contenido = datos[2].split(",");
            String[] codigos = new String[contenido.length];
            int[] cantidades = new int[contenido.length];
            separarCantidades(contenido, codigos, cantidades);
            catalogo.guardarPaquete(buscarProyecto(datos[0]), datos[1], codigos, cantidades,
                    decimal(datos[3]), accion == 5);
        }
        print("Catálogo actualizado.");
    }

    public void ventas(Empleado asesor) {
        hoy = LocalDate.now();
        ventas.actualizar(hoy);
        int accion = opcion("Ventas y pagos", "Contratos", "Separar unidad", "Firmar contrato",
                "Pagar cuota", "Desembolso", "Estado de cuenta", "Comprobantes");
        if (accion < 0) return;
        if (accion == 0) {
            mostrarContratos();
            return;
        }
        if (accion == 1) {
            separar(asesor);
            return;
        }

        String[] datos;
        if (accion == 3) {
            datos = formulario("Pagar cuota", "Contrato", "Número de cuota", "RUC (vacío para boleta)",
                    "Razón social (vacío para boleta)");
        } else if (accion == 2 || accion == 4) {
            datos = formulario("Registrar operación", "Contrato", "RUC (vacío para boleta)",
                    "Razón social (vacío para boleta)");
        } else {
            datos = formulario("Consultar contrato", "Número de contrato");
        }
        if (datos == null) return;
        Venta venta = ventas.buscar(entero(datos[0]));
        if (accion == 2) ventas.firmar(venta, hoy, datos[1], datos[2]);
        if (accion == 3) ventas.pagarCuota(venta, entero(datos[1]), hoy, datos[2], datos[3]);
        if (accion == 4) ventas.desembolsar(venta, hoy, datos[1], datos[2]);
        if (accion == 5) {
            mostrarCuenta(venta);
            return;
        }
        mostrarComprobantes(venta);
    }

    private void separar(Empleado asesor) {
        String[] d = formulario("Separar departamento", "Código de proyecto", "Código de unidad",
                "DNI del cliente", "Copropietarios (opcional)", "Adicionales A1:2,A2:1 (opcional)",
                "Paquetes separados por coma (opcional)", "Cuota inicial total", "Pago de separación",
                "Número de cuotas", "RUC (vacío para boleta)", "Razón social (vacío para boleta)");
        if (d == null) return;
        Proyecto proyecto = buscarProyecto(d[0]);
        String[] contenido = lista(d[4]);
        String[] codigos = new String[contenido.length];
        int[] cantidades = new int[contenido.length];
        separarCantidades(contenido, codigos, cantidades);
        Adicional[] extras = new Adicional[codigos.length];
        for (int i = 0; i < codigos.length; i++) extras[i] = catalogo.buscarAdicional(proyecto, codigos[i]);
        String[] nombres = lista(d[5]);
        Paquete[] paquetes = new Paquete[nombres.length];
        for (int i = 0; i < nombres.length; i++) paquetes[i] = catalogo.buscarPaquete(proyecto, nombres[i].trim());
        Venta venta = ventas.separar(proyecto, buscarUnidad(proyecto, d[1]), buscarCliente(d[2]),
                asesor, d[3], extras, cantidades, paquetes, decimal(d[6]), decimal(d[7]), entero(d[8]), hoy, d[9], d[10]);
        print("Separación registrada. Contrato " + venta.numero + ".");
        mostrarCuenta(venta);
    }

    private void separarCantidades(String[] contenido, String[] codigos, int[] cantidades) {
        for (int i = 0; i < contenido.length; i++) {
            String[] parte = contenido[i].split(":");
            if (parte.length != 2) throw new IllegalArgumentException("Usa el formato código:cantidad.");
            codigos[i] = parte[0].trim();
            cantidades[i] = entero(parte[1].trim());
        }
    }

    private String[] lista(String texto) {
        if (texto.isEmpty()) return new String[0];
        return texto.split(",");
    }

    private void mostrarContratos() {
        DefaultTableModel modelo = tabla("Contrato", "Cliente", "Proyecto", "Unidad", "Estado", "Fecha", "Saldo");
        for (Venta v : ventas.listar())
            modelo.addRow(new Object[]{v.numero, v.cliente.getNombres() + " " + v.cliente.getApellidos(),
                v.proyecto.getCodigo(), v.unidad.getCodigo(), v.estado, v.fecha, v.saldo()});
        mostrarTabla("Contratos", modelo);
    }

    private void mostrarCuenta(Venta venta) {
        DefaultTableModel modelo = tabla("Cuota", "Vencimiento", "Capital", "Interés al día", "Estado");
        for (Cuota cuota : venta.cuotas) {
            String estado = "Pendiente";
            if (cuota.pagada) estado = "Pagada";
            else if (cuota.atraso(hoy) > 0) estado = "Vencida";
            modelo.addRow(new Object[]{cuota.numero, cuota.vence, cuota.importe, cuota.interes(hoy), estado});
        }
        String encabezado = "Contrato " + venta.numero + " · " + venta.estado
                + "\nCopropietarios: " + venta.copropietarios
                + "\nUnidad ajustada S/ " + venta.montoUnidad + " | Adicionales S/ " + venta.montoAdicionales
                + " | Paquetes S/ " + venta.montoPaquetes + " | IGV S/ " + venta.igv
                + "\nTotal S/ " + venta.total + " | Pagado S/ " + venta.pagado() + " | Saldo S/ " + venta.saldo()
                + " | Desembolso pactado S/ " + venta.banco + "\n" + venta.historial;
        mostrarTabla("Estado de cuenta", modelo, encabezado);
    }

    private void mostrarComprobantes(Venta venta) {
        DefaultTableModel modelo = tabla("N.º", "Tipo", "Fecha", "Concepto", "Monto", "Interés", "IGV incluido", "RUC", "Razón social");
        for (int i = 0; i < venta.cantidadPagos; i++) {
            Pago pago = venta.pagos[i];
            modelo.addRow(new Object[]{pago.numero, pago.tipo(), pago.fecha, pago.concepto, pago.capital,
                pago.interes, pago.igv, pago.ruc, pago.razon});
        }
        mostrarTabla("Comprobantes del contrato " + venta.numero, modelo);
    }

    public void obra(IngenieroResidente ingeniero) {
        hoy = LocalDate.now();
        ventas.actualizar(hoy);
        Proyecto proyecto = buscarProyecto(ingeniero.getCodigoProyectoAsignado());
        int accion = opcion("Obra de " + proyecto.getNombre(), "Registrar avance", "Entregar unidad",
                "Registrar garantía", "Cerrar garantía", "Ver avances y garantías");
        if (accion < 0) return;
        if (accion == 0) {
            String[] datos = formulario("Avance", "Torre", "Estructuras (%)", "Albañilería (%)",
                    "Instalaciones (%)", "Acabados (%)");
            if (datos == null) return;
            boolean existe = false;
            for (UnidadInmobiliaria u : proyecto.getUnidades().listarUnidades())
                if (u.getTorre().equalsIgnoreCase(datos[0])) existe = true;
            if (!existe) throw new IllegalArgumentException("Registra primero una unidad de esa torre.");
            obra.registrarAvance(proyecto, datos[0], ingeniero, decimal(datos[1]), decimal(datos[2]),
                    decimal(datos[3]), decimal(datos[4]));
            print("Avance ponderado: " + obra.porcentaje(proyecto, datos[0]) + "%.");
        } else if (accion == 1 || accion == 2) {
            String[] datos;
            if (accion == 1) datos = formulario("Entregar", "Contrato");
            else datos = formulario("Registrar garantía", "Contrato", "Observación");
            if (datos == null) return;
            Venta venta = ventas.buscar(entero(datos[0]));
            if (venta.proyecto != proyecto) throw new IllegalArgumentException("El contrato pertenece a otro proyecto.");
            if (accion == 1) ventas.entregar(venta, obra.porcentaje(proyecto, venta.unidad.getTorre()), hoy);
            else obra.registrarGarantia(venta, datos[1], ingeniero, hoy);
            print("Operación registrada.");
        } else if (accion == 3) {
            String[] datos = formulario("Cerrar garantía", "Número de observación");
            if (datos == null) return;
            obra.cerrarGarantia(entero(datos[0]), hoy, ingeniero);
            print("Garantía cerrada.");
        } else {
            DefaultTableModel modelo = tabla("Tipo", "Torre o contrato", "Detalle", "Estado");
            for (Avance a : obra.listarAvances()) if (a.proyecto == proyecto)
                modelo.addRow(new Object[]{"Avance", a.torre, "Avance ponderado", a.total() + "%"});
            for (Garantia g : obra.listarGarantias()) if (g.venta.proyecto == proyecto)
                modelo.addRow(new Object[]{"Garantía " + g.numero, g.venta.numero, g.observacion,
                    g.cierre == null ? "Abierta" : "Cerrada " + g.cierre});
            mostrarTabla("Obra y garantías", modelo);
        }
    }

    public void reportes() {
        hoy = LocalDate.now();
        ventas.actualizar(hoy);
        int accion = opcion("Reportes", "Inventario", "Productividad", "Cartera morosa", "Ingresos");
        if (accion == 0) mostrarTabla("Inventario", reportes.inventario(proyectos.listarProyectos()));
        if (accion == 1) mostrarTabla("Productividad", reportes.productividad(ventas.listar(), obra.listarAvances()));
        if (accion == 2) mostrarTabla("Cartera morosa", reportes.morosos(ventas.listar(), hoy));
        if (accion == 3) {
            String[] fechas = formulario("Rango de ingresos", "Desde (AAAA-MM-DD)", "Hasta (AAAA-MM-DD)");
            if (fechas != null) {
                try {
                    mostrarTabla("Ingresos", reportes.ingresos(proyectos.listarProyectos(), ventas.listar(),
                            LocalDate.parse(fechas[0]), LocalDate.parse(fechas[1])));
                } catch (java.time.format.DateTimeParseException error) {
                    print("Ingresa fechas válidas con el formato AAAA-MM-DD.");
                }
            }
        }
    }

    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos.listarProyectos()) if (p.getCodigo().equals(codigo)) return p;
        throw new IllegalArgumentException("No existe el proyecto " + codigo + ".");
    }

    private UnidadInmobiliaria buscarUnidad(Proyecto proyecto, String codigo) {
        for (UnidadInmobiliaria u : proyecto.getUnidades().listarUnidades()) if (u.getCodigo().equals(codigo)) return u;
        throw new IllegalArgumentException("No existe la unidad " + codigo + ".");
    }

    private Cliente buscarCliente(String dni) {
        for (Cliente c : clientes.listarClientes()) if (c.getDni().equals(dni)) return c;
        throw new IllegalArgumentException("No existe el cliente con DNI " + dni + ".");
    }

    private int opcion(String titulo, String... opciones) {
        String respuesta = (String) JOptionPane.showInputDialog(padre, "Elige una opción",
                titulo, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (respuesta != null)
            for (int i = 0; i < opciones.length; i++) if (opciones[i].equals(respuesta)) return i;
        return -1;
    }

    static String[] formulario(java.awt.Component padre, String titulo, String[] etiquetas, String[] valores) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 7, 5));
        JTextField[] campos = new JTextField[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            panel.add(new JLabel(etiquetas[i]));
            campos[i] = new JTextField(valores[i], 19);
            panel.add(campos[i]);
        }
        int opcion = JOptionPane.showConfirmDialog(padre, panel, titulo, JOptionPane.OK_CANCEL_OPTION);
        if (opcion != JOptionPane.OK_OPTION) return null;
        String[] datos = new String[etiquetas.length];
        for (int i = 0; i < datos.length; i++) datos[i] = campos[i].getText().trim();
        return datos;
    }

    private String[] formulario(String titulo, String... etiquetas) {
        String[] valores = new String[etiquetas.length];
        for (int i = 0; i < valores.length; i++) valores[i] = "";
        return formulario(padre, titulo, etiquetas, valores);
    }

    private int entero(String valor) {
        try { return Integer.parseInt(valor); }
        catch (NumberFormatException error) { throw new IllegalArgumentException("Ingresa un número entero válido."); }
    }

    private double decimal(String valor) {
        try {
            double numero = Double.parseDouble(valor);
            if (Double.isFinite(numero)) return numero;
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Ingresa un importe válido.");
        }
        throw new IllegalArgumentException("Ingresa un número finito.");
    }

    static DefaultTableModel tabla(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) { return false; }
        };
    }

    private void mostrarTabla(String titulo, DefaultTableModel modelo) {
        mostrarTabla(titulo, modelo, "");
    }

    private void mostrarTabla(String titulo, DefaultTableModel modelo, String encabezado) {
        JTable tabla = new JTable(modelo);
        tabla.setPreferredScrollableViewportSize(new java.awt.Dimension(820, 270));
        JPanel panel = new JPanel(new java.awt.BorderLayout());
        if (!encabezado.isEmpty()) {
            JTextArea detalle = new JTextArea(encabezado, 6, 50);
            detalle.setEditable(false);
            panel.add(new JScrollPane(detalle), java.awt.BorderLayout.NORTH);
        }
        panel.add(new JScrollPane(tabla));
        JOptionPane.showMessageDialog(padre, panel, titulo, JOptionPane.PLAIN_MESSAGE);
    }

    private void print(String texto) {
        JOptionPane.showMessageDialog(padre, texto);
    }
}
