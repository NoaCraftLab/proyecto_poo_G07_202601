package proyecto_poo_g07;

public class Catalogo {
    private Adicional[] adicionales = new Adicional[200];
    private Paquete[] paquetes = new Paquete[200];
    private int cantidadAdicionales;
    private int cantidadPaquetes;

    public Adicional buscarAdicional(Proyecto proyecto, String codigo) {
        for (int i = 0; i < cantidadAdicionales; i++) {
            Adicional dato = adicionales[i];
            if (dato.proyecto == proyecto && dato.codigo.equals(codigo)) return dato;
        }
        throw new IllegalArgumentException("No existe el adicional " + codigo + " en este proyecto.");
    }

    public Paquete buscarPaquete(Proyecto proyecto, String nombre) {
        for (int i = 0; i < cantidadPaquetes; i++) {
            Paquete dato = paquetes[i];
            if (dato.proyecto == proyecto && dato.nombre.equals(nombre)) return dato;
        }
        throw new IllegalArgumentException("No existe el paquete " + nombre + " en este proyecto.");
    }

    public void guardarAdicional(Proyecto proyecto, String codigo, String nombre, double precio,
                                 int stock, boolean modificar) {
        if (codigo.isBlank() || nombre.isBlank() || !Double.isFinite(precio) || precio < 0 || stock < 0)
            throw new IllegalArgumentException("Revisa el código, nombre, precio y stock.");
        if (modificar) {
            Adicional dato = buscarAdicional(proyecto, codigo);
            dato.nombre = nombre;
            dato.precio = precio;
            dato.stock = stock;
            return;
        }
        for (Adicional dato : listarAdicionales()) {
            if (dato.proyecto == proyecto && dato.codigo.equals(codigo))
                throw new IllegalArgumentException("Ya existe ese código en el proyecto.");
        }
        if (cantidadAdicionales == adicionales.length) throw new IllegalArgumentException("Catálogo lleno.");
        adicionales[cantidadAdicionales++] = new Adicional(proyecto, codigo, nombre, precio, stock);
    }

    public void guardarPaquete(Proyecto proyecto, String nombre, String[] codigos, int[] cantidades,
                               double precio, boolean modificar) {
        if (nombre.isBlank() || codigos.length == 0 || codigos.length != cantidades.length
                || !Double.isFinite(precio) || precio < 0)
            throw new IllegalArgumentException("Revisa el nombre, precio y contenido del paquete.");
        Adicional[] contenido = new Adicional[codigos.length];
        for (int i = 0; i < codigos.length; i++) {
            if (cantidades[i] < 1) throw new IllegalArgumentException("La cantidad debe ser positiva.");
            contenido[i] = buscarAdicional(proyecto, codigos[i]);
        }
        if (modificar) {
            Paquete dato = buscarPaquete(proyecto, nombre);
            dato.contenido = contenido;
            dato.cantidades = cantidades;
            dato.precio = precio;
            return;
        }
        for (Paquete dato : listarPaquetes()) {
            if (dato.proyecto == proyecto && dato.nombre.equals(nombre))
                throw new IllegalArgumentException("Ya existe ese paquete en el proyecto.");
        }
        if (cantidadPaquetes == paquetes.length) throw new IllegalArgumentException("Catálogo lleno.");
        paquetes[cantidadPaquetes++] = new Paquete(proyecto, nombre, contenido, cantidades, precio);
    }

    public void eliminarAdicional(Proyecto proyecto, String codigo) {
        Adicional objetivo = buscarAdicional(proyecto, codigo);
        if (objetivo.reservas > 0) throw new IllegalArgumentException("El adicional tiene reservas activas.");
        for (Paquete paquete : listarPaquetes()) {
            for (Adicional adicional : paquete.contenido) {
                if (adicional == objetivo) throw new IllegalArgumentException("El adicional pertenece a un paquete.");
            }
        }
        for (int i = 0; i < cantidadAdicionales; i++) {
            if (adicionales[i] == objetivo) {
                for (int j = i; j < cantidadAdicionales - 1; j++) adicionales[j] = adicionales[j + 1];
                adicionales[--cantidadAdicionales] = null;
                return;
            }
        }
    }

    public void eliminarPaquete(Proyecto proyecto, String nombre) {
        Paquete objetivo = buscarPaquete(proyecto, nombre);
        for (int i = 0; i < cantidadPaquetes; i++) {
            if (paquetes[i] == objetivo) {
                for (int j = i; j < cantidadPaquetes - 1; j++) paquetes[j] = paquetes[j + 1];
                paquetes[--cantidadPaquetes] = null;
                return;
            }
        }
    }

    public Adicional[] listarAdicionales() {
        Adicional[] copia = new Adicional[cantidadAdicionales];
        for (int i = 0; i < cantidadAdicionales; i++) copia[i] = adicionales[i];
        return copia;
    }

    public Paquete[] listarPaquetes() {
        Paquete[] copia = new Paquete[cantidadPaquetes];
        for (int i = 0; i < cantidadPaquetes; i++) copia[i] = paquetes[i];
        return copia;
    }
}

class Adicional {
    Proyecto proyecto;
    String codigo;
    String nombre;
    double precio;
    int stock;
    int reservas;

    Adicional(Proyecto proyecto, String codigo, String nombre, double precio, int stock) {
        this.proyecto = proyecto;
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
}

class Paquete {
    Proyecto proyecto;
    String nombre;
    Adicional[] contenido;
    int[] cantidades;
    double precio;

    Paquete(Proyecto proyecto, String nombre, Adicional[] contenido, int[] cantidades, double precio) {
        this.proyecto = proyecto;
        this.nombre = nombre;
        this.contenido = contenido;
        this.cantidades = cantidades;
        this.precio = precio;
    }

    String detalle() {
        String texto = "";
        for (int i = 0; i < contenido.length; i++) {
            if (i > 0) texto += ", ";
            texto += contenido[i].codigo + ":" + cantidades[i];
        }
        return texto;
    }
}
