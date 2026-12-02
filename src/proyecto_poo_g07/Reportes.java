package proyecto_poo_g07;

import java.time.LocalDate;
import javax.swing.table.DefaultTableModel;

public class Reportes {
    public DefaultTableModel inventario(Proyecto[] proyectos) {
        DefaultTableModel modelo = VentanaOperaciones.tabla("Proyecto", "Torre", "Disponible",
                "Separada", "Vendida", "Entregada", "% vendido");
        int[] general = new int[4];
        for (Proyecto p : proyectos) {
            UnidadInmobiliaria[] unidades = p.getUnidades().listarUnidades();
            String[] torres = new String[unidades.length];
            int cantidad = 0;
            for (UnidadInmobiliaria unidad : unidades) {
                boolean existe = false;
                for (int i = 0; i < cantidad; i++) if (torres[i].equalsIgnoreCase(unidad.getTorre())) existe = true;
                if (!existe) torres[cantidad++] = unidad.getTorre();
            }
            int[] subtotal = new int[4];
            for (int i = 0; i < cantidad; i++) {
                int[] conteo = new int[4];
                for (UnidadInmobiliaria u : unidades) {
                    if (u.getTorre().equalsIgnoreCase(torres[i])) {
                        if (u.getEstado().equals("Disponible")) conteo[0]++;
                        if (u.getEstado().equals("Separada")) conteo[1]++;
                        if (u.getEstado().equals("Vendida")) conteo[2]++;
                        if (u.getEstado().equals("Entregada")) conteo[3]++;
                    }
                }
                filaInventario(modelo, p.getNombre(), torres[i], conteo);
                for (int j = 0; j < 4; j++) subtotal[j] += conteo[j];
            }
            filaInventario(modelo, p.getNombre(), "Total proyecto", subtotal);
            for (int j = 0; j < 4; j++) general[j] += subtotal[j];
        }
        filaInventario(modelo, "Total general", "", general);
        return modelo;
    }

    private void filaInventario(DefaultTableModel modelo, String proyecto, String torre, int[] conteo) {
        int total = conteo[0] + conteo[1] + conteo[2] + conteo[3];
        double porcentaje = 0;
        if (total > 0) porcentaje = GestionVentas.redondear((conteo[2] + conteo[3]) * 100.0 / total);
        modelo.addRow(new Object[]{proyecto, torre, conteo[0], conteo[1], conteo[2], conteo[3], porcentaje});
    }

    public DefaultTableModel productividad(Venta[] ventas, Avance[] avances) {
        DefaultTableModel modelo = VentanaOperaciones.tabla("Personal", "Proyecto / torre",
                "Ventas cerradas", "Monto vendido", "Avance");
        String[] asesores = new String[ventas.length];
        String[] nombres = new String[ventas.length];
        int[] conteos = new int[ventas.length];
        double[] montos = new double[ventas.length];
        int cantidad = 0;
        int totalVentas = 0;
        double totalMonto = 0;
        for (Venta venta : ventas) {
            if (venta.estado.equals("Separada") || venta.estado.equals("Desistida")) continue;
            int posicion = -1;
            for (int i = 0; i < cantidad; i++) if (asesores[i].equals(venta.asesor.getDni())) posicion = i;
            if (posicion == -1) {
                posicion = cantidad++;
                asesores[posicion] = venta.asesor.getDni();
                nombres[posicion] = venta.asesor.getNombres() + " " + venta.asesor.getApellidos();
            }
            conteos[posicion]++;
            montos[posicion] += venta.total;
            totalVentas++;
            totalMonto += venta.total;
        }
        for (int i = 0; i < cantidad; i++)
            modelo.addRow(new Object[]{nombres[i], "", conteos[i], GestionVentas.redondear(montos[i]), ""});
        for (Avance a : avances)
            modelo.addRow(new Object[]{a.ingeniero.getNombres() + " " + a.ingeniero.getApellidos(),
                a.proyecto.getNombre() + " / " + a.torre, "", "", a.total() + "%"});
        modelo.addRow(new Object[]{"Total ventas", "", totalVentas, GestionVentas.redondear(totalMonto), ""});
        return modelo;
    }

    public DefaultTableModel morosos(Venta[] ventas, LocalDate hoy) {
        DefaultTableModel modelo = VentanaOperaciones.tabla("Cliente", "Contrato", "Cuota",
                "Vencimiento", "Días de atraso", "Capital", "Interés", "Adeudado");
        double totalCapital = 0;
        double totalInteres = 0;
        for (Venta venta : ventas) {
            if (!venta.estado.equals("Contrato Firmado") && !venta.estado.equals("En Morosidad")) continue;
            for (Cuota cuota : venta.cuotas) {
                long atraso = cuota.atraso(hoy);
                if (atraso > 0) {
                    double interes = cuota.interes(hoy);
                    modelo.addRow(new Object[]{venta.cliente.getNombres() + " " + venta.cliente.getApellidos(),
                        venta.numero, cuota.numero, cuota.vence, atraso, cuota.importe, interes,
                        GestionVentas.redondear(cuota.importe + interes)});
                    totalCapital += cuota.importe;
                    totalInteres += interes;
                }
            }
        }
        modelo.addRow(new Object[]{"Total", "", "", "", "", GestionVentas.redondear(totalCapital),
            GestionVentas.redondear(totalInteres), GestionVentas.redondear(totalCapital + totalInteres)});
        return modelo;
    }

    public DefaultTableModel ingresos(Proyecto[] proyectos, Venta[] ventas, LocalDate desde, LocalDate hasta) {
        if (hasta.isBefore(desde)) throw new IllegalArgumentException("La fecha final es anterior a la inicial.");
        DefaultTableModel modelo = VentanaOperaciones.tabla("Proyecto", "Unidades (incluye IGV)",
                "Adicionales", "Paquetes", "Intereses", "Total");
        double[] general = new double[4];
        for (Proyecto p : proyectos) {
            double[] importe = new double[4];
            for (Venta v : ventas) {
                if (v.proyecto != p) continue;
                for (int i = 0; i < v.cantidadPagos; i++) {
                    Pago pago = v.pagos[i];
                    if (!pago.fecha.isBefore(desde) && !pago.fecha.isAfter(hasta)) {
                        double adicionales = GestionVentas.redondear(pago.capital * v.montoAdicionales / v.total);
                        double paquetes = GestionVentas.redondear(pago.capital * v.montoPaquetes / v.total);
                        importe[0] += pago.capital - adicionales - paquetes;
                        importe[1] += adicionales;
                        importe[2] += paquetes;
                        importe[3] += pago.interes;
                    }
                }
            }
            filaIngreso(modelo, p.getNombre(), importe);
            for (int i = 0; i < 4; i++) general[i] += importe[i];
        }
        filaIngreso(modelo, "Total", general);
        return modelo;
    }

    private void filaIngreso(DefaultTableModel modelo, String nombre, double[] m) {
        modelo.addRow(new Object[]{nombre, GestionVentas.redondear(m[0]), GestionVentas.redondear(m[1]),
            GestionVentas.redondear(m[2]), GestionVentas.redondear(m[3]),
            GestionVentas.redondear(m[0] + m[1] + m[2] + m[3])});
    }
}
