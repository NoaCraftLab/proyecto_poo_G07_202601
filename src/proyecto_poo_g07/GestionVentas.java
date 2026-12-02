package proyecto_poo_g07;

import java.time.LocalDate;

public class GestionVentas {
    private Venta[] ventas = new Venta[200];
    private int cantidad;
    private int siguienteComprobante = 1;

    public Venta separar(Proyecto proyecto, UnidadInmobiliaria unidad, Cliente cliente, Empleado asesor,
            String copropietarios, Adicional[] extras, int[] cantidades, Paquete[] paquetes,
            double inicial, double separacion, int cuotas, LocalDate fecha, String ruc, String razon) {
        validarFactura(ruc, razon);
        actualizar(fecha);
        if (cantidad == ventas.length) throw new IllegalArgumentException("Se alcanzó la capacidad de ventas.");
        if (!unidad.getEstado().equals("Disponible"))
            throw new IllegalArgumentException("La unidad " + unidad.getCodigo() + " ya no está disponible.");
        if (cuotas < 1 || cuotas > 24) throw new IllegalArgumentException("Ingresa entre 1 y 24 cuotas.");
        Venta venta = new Venta(cantidad + 1, proyecto, unidad, cliente, asesor, copropietarios, fecha);
        if (extras.length != cantidades.length) throw new IllegalArgumentException("Revisa las cantidades.");
        for (int i = 0; i < extras.length; i++) {
            if (cantidades[i] < 1) throw new IllegalArgumentException("Cada cantidad debe ser positiva.");
            venta.agregarStock(extras[i], cantidades[i]);
            venta.montoAdicionales += extras[i].precio * cantidades[i];
        }
        for (Paquete paquete : paquetes) {
            venta.montoPaquetes += paquete.precio;
            for (int i = 0; i < paquete.contenido.length; i++)
                venta.agregarStock(paquete.contenido[i], paquete.cantidades[i]);
        }
        for (int i = 0; i < venta.cantidadStock; i++) {
            if (venta.stock[i].stock < venta.cantidades[i])
                throw new IllegalArgumentException("Stock insuficiente de " + venta.stock[i].nombre + ".");
        }
        ModalidadCompra modalidad = cliente.getModalidad();
        double base = modalidad.calcularPrecio(unidad.calcularPrecio());
        venta.montoUnidad = redondear(base);
        venta.igv = redondear(base * 0.50 * 0.18);
        venta.total = redondear(venta.montoUnidad + venta.igv + venta.montoAdicionales + venta.montoPaquetes);
        if (venta.total <= 0) throw new IllegalArgumentException("El total de la venta debe ser positivo.");
        if (!Double.isFinite(inicial) || !Double.isFinite(separacion)
                || inicial < modalidad.calcularInicialMinima(unidad.calcularPrecio()) || inicial > venta.total)
            throw new IllegalArgumentException("La inicial no cumple el mínimo o supera el total.");
        if (redondear(separacion) <= 0 || separacion > inicial)
            throw new IllegalArgumentException("La separación debe ser positiva y menor o igual a la inicial.");
        venta.inicial = redondear(inicial);
        venta.separacion = redondear(separacion);
        double restante = redondear(venta.total - venta.inicial);
        if (!(modalidad instanceof Contado)) {
            venta.banco = redondear(restante * 0.80);
            restante = redondear(restante - venta.banco);
        }
        long centimos = Math.round(restante * 100.0);
        long porCuota = centimos / cuotas;
        long residuo = centimos % cuotas;
        venta.cuotas = new Cuota[restante > 0 ? cuotas : 0];
        for (int i = 0; i < venta.cuotas.length; i++) {
            double importe = porCuota / 100.0;
            if (i < residuo) importe = (porCuota + 1) / 100.0;
            if (importe > cliente.getIngresoMensual() * 0.30)
                throw new IllegalArgumentException("La cuota supera el 30% del ingreso mensual familiar.");
            venta.cuotas[i] = new Cuota(i + 1, fecha.plusMonths(i + 1), importe);
        }
        for (int i = 0; i < venta.cantidadStock; i++) {
            venta.stock[i].stock -= venta.cantidades[i];
            venta.stock[i].reservas += venta.cantidades[i];
        }
        venta.cambiarEstado("Separada", fecha);
        unidad.setEstado("Separada");
        registrarPago(venta, fecha, "Separación", venta.separacion, 0, ruc, razon);
        ventas[cantidad++] = venta;
        return venta;
    }

    public void firmar(Venta venta, LocalDate fecha, String ruc, String razon) {
        actualizar(fecha);
        if (!venta.estado.equals("Separada")) throw new IllegalArgumentException("La venta ya no admite firma.");
        validarFactura(ruc, razon);
        double importe = redondear(venta.inicial - venta.separacion);
        if (importe > 0) registrarPago(venta, fecha, "Cuota inicial", importe, 0, ruc, razon);
        venta.cambiarEstado("Contrato Firmado", fecha);
        venta.unidad.setEstado("Vendida");
        for (int i = 0; i < venta.cantidadStock; i++) venta.stock[i].reservas -= venta.cantidades[i];
        actualizar(fecha);
    }

    public void pagarCuota(Venta venta, int numero, LocalDate fecha, String ruc, String razon) {
        exigirContrato(venta);
        validarFactura(ruc, razon);
        if (numero < 1 || numero > venta.cuotas.length) throw new IllegalArgumentException("Número de cuota incorrecto.");
        Cuota cuota = venta.cuotas[numero - 1];
        if (cuota.pagada) throw new IllegalArgumentException("Ya se pagó esa cuota.");
        registrarPago(venta, fecha, "Cuota " + numero, cuota.importe, cuota.interes(fecha), ruc, razon);
        cuota.pagada = true;
        actualizar(fecha);
    }

    public void desembolsar(Venta venta, LocalDate fecha, String ruc, String razon) {
        exigirContrato(venta);
        validarFactura(ruc, razon);
        if (venta.banco <= 0 || venta.desembolsado) throw new IllegalArgumentException("No hay desembolso pendiente.");
        registrarPago(venta, fecha, "Desembolso bancario", venta.banco, 0, ruc, razon);
        venta.desembolsado = true;
    }

    public void entregar(Venta venta, double avance, LocalDate fecha) {
        exigirContrato(venta);
        if (avance < 100 || venta.saldo() > 0)
            throw new IllegalArgumentException("Para entregar se requiere avance de 100% y saldo cero.");
        for (Cuota cuota : venta.cuotas) cuota.pagada = true;
        venta.cambiarEstado("Entregada", fecha);
        venta.unidad.setEstado("Entregada");
    }

    public void actualizar(LocalDate fecha) {
        for (int i = 0; i < cantidad; i++) {
            Venta venta = ventas[i];
            if (venta.estado.equals("Separada") && !fecha.isBefore(venta.fecha.plusDays(15))) {
                venta.cambiarEstado("Desistida", fecha);
                venta.unidad.setEstado("Disponible");
                for (int j = 0; j < venta.cantidadStock; j++) {
                    venta.stock[j].stock += venta.cantidades[j];
                    venta.stock[j].reservas -= venta.cantidades[j];
                }
            } else if (venta.estado.equals("Contrato Firmado") || venta.estado.equals("En Morosidad")) {
                int vencidas = 0;
                for (Cuota cuota : venta.cuotas) if (!cuota.pagada && fecha.isAfter(cuota.vence)) vencidas++;
                if (vencidas >= 3) venta.cambiarEstado("En Morosidad", fecha);
                else venta.cambiarEstado("Contrato Firmado", fecha);
            }
        }
    }

    private void exigirContrato(Venta venta) {
        if (!venta.estado.equals("Contrato Firmado") && !venta.estado.equals("En Morosidad"))
            throw new IllegalArgumentException("La venta debe tener un contrato firmado y estar activa.");
    }

    private void validarFactura(String ruc, String razon) {
        if (!ruc.isEmpty() || !razon.isEmpty()) {
            if (!ruc.matches("[0-9]{11}") || razon.isBlank())
                throw new IllegalArgumentException("La factura requiere RUC de 11 dígitos y razón social.");
        }
    }

    private void registrarPago(Venta venta, LocalDate fecha, String concepto, double capital, double interes,
                               String ruc, String razon) {
        double impuesto = redondear(capital * venta.igv / venta.total);
        venta.pagos[venta.cantidadPagos++] = new Pago(siguienteComprobante++, fecha, concepto,
                capital, interes, impuesto, ruc, razon);
    }

    public Venta[] listar() {
        Venta[] copia = new Venta[cantidad];
        for (int i = 0; i < cantidad; i++) copia[i] = ventas[i];
        return copia;
    }

    public Venta buscar(int numero) {
        for (int i = 0; i < cantidad; i++) if (ventas[i].numero == numero) return ventas[i];
        throw new IllegalArgumentException("No existe el contrato " + numero + ".");
    }

    static double redondear(double monto) {
        return Math.round(monto * 100.0) / 100.0;
    }
}
