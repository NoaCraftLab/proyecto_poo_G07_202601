package proyecto_poo_g07;

public class Duplex extends UnidadInmobiliaria {
    public Duplex(String codigo, String torre, int piso, double areaTechada,
            double areaLibre, int dormitorios, String vista, double precioBasePorMetroCuadrado) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBasePorMetroCuadrado);
    }

    @Override
    public double calcularPrecio() {
        return (getAreaTechada() + getAreaLibre() * 0.50) * getPrecioBasePorMetroCuadrado();
    }
}
