package proyecto_poo_g07;

public class IngenieroResidente extends Empleado {

    private String cip;
    private String codigoProyectoAsignado;

    public IngenieroResidente(String dni, String nombres, String apellidos,
                             String usuario, String contrasena,
                             String cip, String codigoProyectoAsignado) {
        super(dni, nombres, apellidos, usuario, contrasena, "Ingeniero Residente");
        this.cip = cip;
        this.codigoProyectoAsignado = codigoProyectoAsignado;
    }

    public String getCip() {
        return cip;
    }

    public String getCodigoProyectoAsignado() {
        return codigoProyectoAsignado;
    }
}