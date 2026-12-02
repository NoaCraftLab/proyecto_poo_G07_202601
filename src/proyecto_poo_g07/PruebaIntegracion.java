package proyecto_poo_g07;

import java.time.LocalDate;

public class PruebaIntegracion {
    public static void main(String[] args) {
        LocalDate fecha = LocalDate.of(2026, 12, 1);
        Proyecto p = new Proyecto("P001", "Las Torres", "Av. Lima 100", "Surco", 2, 12, "2027-12-01");
        UnidadInmobiliaria u = new Flat("A-101", "A", 1, 80, 0, 3, "Exterior", 1000);
        p.getUnidades().registrarUnidadInmobiliaria(u);
        Cliente c = new Cliente("10000000", "Ana", "Díaz", "Soltero", "", "999999999", "ana@example.com",
                100000, new Hipotecario());
        Empleado asesor = new Empleado("20000000", "Luis", "Soto", "luis", "clave", "Asesor Inmobiliario");
        IngenieroResidente ingeniero = new IngenieroResidente("30000000", "Eva", "Ruiz",
                "eva", "clave", "10000", "P001");

        Catalogo catalogo = new Catalogo();
        catalogo.guardarAdicional(p, "A01", "Depósito", 500, 3, false);
        catalogo.guardarPaquete(p, "Equipado", new String[]{"A01"}, new int[]{2}, 700, false);
        Adicional a = catalogo.buscarAdicional(p, "A01");
        Paquete paquete = catalogo.buscarPaquete(p, "Equipado");
        GestionVentas gestion = new GestionVentas();

        Venta v1 = gestion.separar(p, u, c, asesor, "", new Adicional[]{a}, new int[]{1},
                new Paquete[]{paquete}, 9000, 1000, 4, fecha, "", "");
        comprobar(a.stock == 0 && u.getEstado().equals("Separada"), "Reserva el stock acumulado.");
        try {
            gestion.separar(p, u, c, asesor, "", new Adicional[0], new int[0],
                    new Paquete[0], 9000, 1000, 4, fecha, "", "");
            throw new IllegalStateException("Se duplicó la separación.");
        } catch (IllegalArgumentException correcto) {
            print("Rechaza una segunda separación de la misma unidad.");
        }
        gestion.actualizar(fecha.plusDays(15));
        comprobar(v1.estado.equals("Desistida") && a.stock == 3 && u.getEstado().equals("Disponible"),
                "La separación vencida devuelve el stock y libera la unidad.");

        LocalDate nuevaFecha = fecha.plusDays(16);
        Venta v2 = gestion.separar(p, u, c, asesor, "", new Adicional[]{a}, new int[]{1},
                new Paquete[]{paquete}, 9000, 1000, 4, nuevaFecha, "12345678901", "Empresa Prueba");
        comprobar(v2.pagos[0].tipo().equals("Factura"), "Emite factura con RUC y razón social.");
        gestion.firmar(v2, nuevaFecha, "", "");
        comprobar(u.getEstado().equals("Vendida"), "La firma actualiza la unidad.");
        LocalDate mora = nuevaFecha.plusMonths(4).plusDays(3);
        gestion.actualizar(mora);
        comprobar(v2.estado.equals("En Morosidad"), "Detecta tres o más cuotas vencidas.");
        comprobar(v2.cuotas[0].interes(mora) > 0, "Calcula interés sobre la cuota vencida.");

        GestionObra obra = new GestionObra();
        obra.registrarAvance(p, "A", ingeniero, 100, 100, 100, 95);
        try {
            gestion.entregar(v2, obra.porcentaje(p, "A"), mora);
            throw new IllegalStateException("Se entregó una venta incompleta.");
        } catch (IllegalArgumentException correcto) {
            print("Bloquea entrega con avance incompleto y saldo.");
        }
        gestion.desembolsar(v2, mora, "", "");
        for (int i = 1; i <= v2.cuotas.length; i++) gestion.pagarCuota(v2, i, mora, "", "");
        comprobar(v2.saldo() == 0, "Los pagos dejan saldo cero.");
        obra.registrarAvance(p, "A", ingeniero, 100, 100, 100, 100);
        gestion.entregar(v2, obra.porcentaje(p, "A"), mora);
        obra.registrarGarantia(v2, "Revisar puerta", ingeniero, mora);
        obra.cerrarGarantia(1, mora, ingeniero);
        comprobar(obra.listarGarantias()[0].cierre.equals(mora)
                && u.getEstado().equals("Entregada"), "Registra entrega y cierre de garantía.");

        Reportes reporte = new Reportes();
        Proyecto[] proyectos = {p};
        comprobar(reporte.inventario(proyectos).getRowCount() == 3, "Genera inventario con totales.");
        comprobar(reporte.productividad(gestion.listar(), obra.listarAvances()).getRowCount() == 3,
                "Genera productividad de ventas y avance.");
        comprobar(reporte.ingresos(proyectos, gestion.listar(), fecha, mora).getRowCount() == 2,
                "Genera ingresos de un rango con totales.");
        comprobar(reporte.morosos(gestion.listar(), mora).getRowCount() == 1,
                "La cartera queda sin deudas después de la entrega.");
    }

    private static void comprobar(boolean condicion, String texto) {
        if (!condicion) throw new IllegalStateException(texto);
        print(texto);
    }

    private static void print(String texto) {
        System.out.println(texto);
    }
}
