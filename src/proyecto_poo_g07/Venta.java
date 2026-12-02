package proyecto_poo_g07;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Venta {
    int numero;
    Proyecto proyecto;
    UnidadInmobiliaria unidad;
    Cliente cliente;
    Empleado asesor;
    String copropietarios;
    LocalDate fecha;
    String estado = "";
    String historial = "";
    double montoUnidad;
    double montoAdicionales;
    double montoPaquetes;
    double igv;
    double total;
    double inicial;
    double separacion;
    double banco;
    boolean desembolsado;
    Cuota[] cuotas;
    Pago[] pagos = new Pago[30];
    int cantidadPagos;
    Adicional[] stock = new Adicional[200];
    int[] cantidades = new int[200];
    int cantidadStock;

    Venta(int numero, Proyecto proyecto, UnidadInmobiliaria unidad, Cliente cliente,
          Empleado asesor, String copropietarios, LocalDate fecha) {
        this.numero = numero;
        this.proyecto = proyecto;
        this.unidad = unidad;
        this.cliente = cliente;
        this.asesor = asesor;
        this.copropietarios = copropietarios;
        this.fecha = fecha;
    }

    void agregarStock(Adicional adicional, int cantidad) {
        for (int i = 0; i < cantidadStock; i++) {
            if (stock[i] == adicional) {
                cantidades[i] += cantidad;
                return;
            }
        }
        stock[cantidadStock] = adicional;
        cantidades[cantidadStock++] = cantidad;
    }

    void cambiarEstado(String nuevo, LocalDate fecha) {
        if (!estado.equals(nuevo)) {
            estado = nuevo;
            historial += fecha + " · " + nuevo + "\n";
        }
    }

    double pagado() {
        double monto = 0;
        for (int i = 0; i < cantidadPagos; i++) monto += pagos[i].capital;
        return GestionVentas.redondear(monto);
    }

    double saldo() {
        return GestionVentas.redondear(total - pagado());
    }
}

class Cuota {
    int numero;
    LocalDate vence;
    double importe;
    boolean pagada;

    Cuota(int numero, LocalDate vence, double importe) {
        this.numero = numero;
        this.vence = vence;
        this.importe = importe;
    }

    long atraso(LocalDate fecha) {
        if (pagada || !fecha.isAfter(vence)) return 0;
        return ChronoUnit.DAYS.between(vence, fecha);
    }

    double interes(LocalDate fecha) {
        return GestionVentas.redondear(importe * 0.0005 * atraso(fecha));
    }
}

class Pago {
    int numero;
    LocalDate fecha;
    String concepto;
    double capital;
    double interes;
    double igv;
    String ruc;
    String razon;

    Pago(int numero, LocalDate fecha, String concepto, double capital, double interes,
         double igv, String ruc, String razon) {
        this.numero = numero;
        this.fecha = fecha;
        this.concepto = concepto;
        this.capital = capital;
        this.interes = interes;
        this.igv = igv;
        this.ruc = ruc;
        this.razon = razon;
    }

    String tipo() {
        if (ruc.isEmpty()) return "Boleta";
        return "Factura";
    }
}
