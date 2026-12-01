/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_poo_g07;

/**
 *
 * @author rlope
 */
public abstract class UnidadInmobiliaria{
    
    private String codigo;
    private String torre;
    private int piso;
    private double areaTechada;
    private double areaLibre;
    private int dormitorios;
    private String vista;
    private double precioBasePorMetroCuadrado;
    private String estado;

    public UnidadInmobiliaria(String codigo, int piso, double areaTechada, double areaLibre, int dormitorios, String vista, double precioBasePorMetroCuadrado) {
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
    
    

    public double getAreaTechada() {
        return areaTechada;
    }

    public double getPrecioBasePorMetroCuadrado() {
        return precioBasePorMetroCuadrado;
    }
    
    public abstract double calcularPrecio();
        
                
    
}
