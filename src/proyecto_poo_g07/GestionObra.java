package proyecto_poo_g07;

import java.time.LocalDate;

public class GestionObra {
    private Avance[] avances = new Avance[300];
    private int cantidadAvances;
    private Garantia[] garantias = new Garantia[300];
    private int cantidadGarantias;

    public void registrarAvance(Proyecto proyecto, String torre, Empleado ingeniero,
                                 double estructuras, double albanileria, double instalaciones, double acabados) {
        if (!valido(estructuras) || !valido(albanileria) || !valido(instalaciones) || !valido(acabados))
            throw new IllegalArgumentException("Cada partida debe estar entre 0 y 100.");
        Avance avance = buscarAvance(proyecto, torre);
        if (avance == null) {
            if (cantidadAvances == avances.length) throw new IllegalArgumentException("No hay espacio para más torres.");
            avance = new Avance(proyecto, torre);
            avances[cantidadAvances++] = avance;
        }
        avance.ingeniero = ingeniero;
        avance.estructuras = estructuras;
        avance.albanileria = albanileria;
        avance.instalaciones = instalaciones;
        avance.acabados = acabados;
    }

    private boolean valido(double porcentaje) {
        return Double.isFinite(porcentaje) && porcentaje >= 0 && porcentaje <= 100;
    }

    Avance buscarAvance(Proyecto proyecto, String torre) {
        for (int i = 0; i < cantidadAvances; i++) {
            if (avances[i].proyecto == proyecto && avances[i].torre.equalsIgnoreCase(torre)) return avances[i];
        }
        return null;
    }

    public double porcentaje(Proyecto proyecto, String torre) {
        Avance avance = buscarAvance(proyecto, torre);
        if (avance == null) return 0;
        return avance.total();
    }

    Avance[] listarAvances() {
        Avance[] copia = new Avance[cantidadAvances];
        for (int i = 0; i < cantidadAvances; i++) copia[i] = avances[i];
        return copia;
    }

    public void registrarGarantia(Venta venta, String observacion, Empleado ingeniero, LocalDate fecha) {
        if (!venta.estado.equals("Entregada") || observacion.isBlank())
            throw new IllegalArgumentException("Se requiere una venta entregada y una observación.");
        if (cantidadGarantias == garantias.length) throw new IllegalArgumentException("No hay espacio para garantías.");
        garantias[cantidadGarantias] = new Garantia(cantidadGarantias + 1, venta, observacion, ingeniero, fecha);
        cantidadGarantias++;
    }

    public void cerrarGarantia(int numero, LocalDate fecha, Empleado ingeniero) {
        if (numero < 1 || numero > cantidadGarantias) throw new IllegalArgumentException("No existe esa garantía.");
        Garantia garantia = garantias[numero - 1];
        if (garantia.cierre != null) throw new IllegalArgumentException("La garantía ya está cerrada.");
        if (!((IngenieroResidente) ingeniero).getCodigoProyectoAsignado().equals(garantia.venta.proyecto.getCodigo()))
            throw new IllegalArgumentException("La garantía pertenece a otro proyecto.");
        garantia.cierre = fecha;
    }

    Garantia[] listarGarantias() {
        Garantia[] copia = new Garantia[cantidadGarantias];
        for (int i = 0; i < cantidadGarantias; i++) copia[i] = garantias[i];
        return copia;
    }
}

class Avance {
    Proyecto proyecto;
    String torre;
    Empleado ingeniero;
    double estructuras;
    double albanileria;
    double instalaciones;
    double acabados;

    Avance(Proyecto proyecto, String torre) {
        this.proyecto = proyecto;
        this.torre = torre;
    }

    double total() {
        return (estructuras * 35 + albanileria * 20 + instalaciones * 20 + acabados * 25) / 100;
    }
}

class Garantia {
    int numero;
    Venta venta;
    String observacion;
    Empleado ingeniero;
    LocalDate fecha;
    LocalDate cierre;

    Garantia(int numero, Venta venta, String observacion, Empleado ingeniero, LocalDate fecha) {
        this.numero = numero;
        this.venta = venta;
        this.observacion = observacion;
        this.ingeniero = ingeniero;
        this.fecha = fecha;
    }
}
