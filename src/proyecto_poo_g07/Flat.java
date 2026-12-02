package proyecto_poo_g07;

public class Flat extends UnidadInmobiliaria {
    public Flat(String codigo, String torre, int piso, double areaTechada,
            double areaLibre, int dormitorios, String vista, double precioBasePorMetroCuadrado) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBasePorMetroCuadrado);
    }

    @Override
    public double calcularPrecio() {
        double precio = getAreaTechada() * getPrecioBasePorMetroCuadrado();
        if (getPiso() >= 5) {
            precio = precio + precio * 0.01 * (getPiso() - 4);
        }
        return precio;
    }
}
