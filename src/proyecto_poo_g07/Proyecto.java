package proyecto_poo_g07;

public class Proyecto {
    private GestionUnidades unidades = new GestionUnidades(300);
    private String codigo;
    private String nombre;
    private String direccion;
    private String distrito;
    private int cantidadTorres;
    private int cantidadPisos;
    private String fechaEntrega;

    public Proyecto(String codigo, String nombre, String direccion, String distrito, int cantidadTorres, int cantidadPisos, String fechaEntrega) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.distrito = distrito;
        this.cantidadTorres = cantidadTorres;
        this.cantidadPisos = cantidadPisos;
        this.fechaEntrega = fechaEntrega;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getDistrito() {
        return distrito;
    }

    public int getCantidadTorres() {
        return cantidadTorres;
    }

    public int getCantidadPisos() {
        return cantidadPisos;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }


    public GestionUnidades getUnidades() {
        return unidades;
    }

    void copiarDatos(Proyecto nuevo) {
        codigo = nuevo.codigo;
        nombre = nuevo.nombre;
        direccion = nuevo.direccion;
        distrito = nuevo.distrito;
        cantidadTorres = nuevo.cantidadTorres;
        cantidadPisos = nuevo.cantidadPisos;
        fechaEntrega = nuevo.fechaEntrega;
    }
}
