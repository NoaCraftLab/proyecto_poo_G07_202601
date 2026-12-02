package proyecto_poo_g07;

public class Hipotecario implements ModalidadCompra {
    public String getNombre() {
        return "Crédito Hipotecario";
    }

    public double calcularPrecio(double precio) {
        return precio;
    }

    public double calcularInicialMinima(double precio) {
        return precio * 0.10;
    }
}
