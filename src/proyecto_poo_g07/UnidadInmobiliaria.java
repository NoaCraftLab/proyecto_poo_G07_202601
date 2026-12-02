package proyecto_poo_g07;

public abstract class UnidadInmobiliaria {
    private String codigo;
    private String torre;
    private int piso;
    private double areaTechada;
    private double areaLibre;
    private int dormitorios;
    private String vista;
    private double precioBasePorMetroCuadrado;
    private String estado;

    public UnidadInmobiliaria(String codigo, String torre, int piso,
            double areaTechada, double areaLibre, int dormitorios, String vista,
            double precioBasePorMetroCuadrado) {
        this.codigo = codigo;
        this.torre = torre;
        this.piso = piso;
        this.areaTechada = areaTechada;
        this.areaLibre = areaLibre;
        this.dormitorios = dormitorios;
        this.vista = vista;
        this.precioBasePorMetroCuadrado = precioBasePorMetroCuadrado;
        this.estado = "Disponible";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTorre() {
        return torre;
    }

    public int getPiso() {
        return piso;
    }

    public double getAreaTechada() {
        return areaTechada;
    }

    public double getAreaLibre() {
        return areaLibre;
    }

    public int getDormitorios() {
        return dormitorios;
    }

    public String getVista() {
        return vista;
    }

    public double getPrecioBasePorMetroCuadrado() {
        return precioBasePorMetroCuadrado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public abstract double calcularPrecio();
}
