package proyecto_poo_g07;

public class Contado implements ModalidadCompra {
    public String getNombre() {
        return "Contado";
    }

    public double calcularPrecio(double precio) {
        return precio * 0.95;
    }

    public double calcularInicialMinima(double precio) {
        return 0;
    }
}
