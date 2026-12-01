/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_poo_g07;

/**
 *
 * @author rlope
 */
public class Flat extends UnidadInmobiliaria {

    public Flat(String codigo, int piso, 
            double areaTechada, double areaLibre, 
            int dormitorios, String vista, 
            double precioBasePorMetroCuadrado) {
        super(codigo, piso, areaTechada, areaLibre, 
                dormitorios, vista, precioBasePorMetroCuadrado);
    }

    @Override
    public double calcularPrecio() {
        return 0;
    }
    
    
}


    
