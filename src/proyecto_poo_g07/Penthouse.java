package proyecto_poo_g07;

public class Penthouse extends UnidadInmobiliaria {
    public Penthouse(String codigo, String torre, int piso, double areaTechada,
            double areaLibre, int dormitorios, String vista, double precioBasePorMetroCuadrado) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBasePorMetroCuadrado);
    }

    @Override
    public double calcularPrecio() {
        double precio = (getAreaTechada() + getAreaLibre()) * getPrecioBasePorMetroCuadrado();
        if (getVista().equals("Exterior")) {
            precio = precio * 1.10;
        }
        return precio;
    }
}
