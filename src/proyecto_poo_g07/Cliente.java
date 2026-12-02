package proyecto_poo_g07;

public class Cliente {
    private String dni;
    private String nombres;
    private String apellidos;
    private String estadoCivil;
    private String datosConyuge;
    private String telefono;
    private String correo;
    private double ingresoMensual;
    private ModalidadCompra modalidad;

    public Cliente(String dni, String nombres, String apellidos, String estadoCivil, String datosConyuge, String telefono, String correo, double ingresoMensual, ModalidadCompra modalidad) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.estadoCivil = estadoCivil;
        this.datosConyuge = datosConyuge;
        this.telefono = telefono;
        this.correo = correo;
        this.ingresoMensual = ingresoMensual;
        this.modalidad = modalidad;
    }

    public String getDni() {
        return dni;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public String getDatosConyuge() {
        return datosConyuge;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public double getIngresoMensual() {
        return ingresoMensual;
    }

    public ModalidadCompra getModalidad() {
        return modalidad;
    }


}
