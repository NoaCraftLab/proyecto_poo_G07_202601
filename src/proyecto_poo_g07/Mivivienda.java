package proyecto_poo_g07;

public class Mivivienda implements ModalidadCompra {
    public String getNombre() {
        return "Crédito Mivivienda";
    }

    public double calcularPrecio(double precio) {
        if (precio <= 350000 && precio >= 10000) {
            return precio - 10000;
        }
        return precio;
    }

    public double calcularInicialMinima(double precio) {
        return calcularPrecio(precio) * 0.10;
    }
}
