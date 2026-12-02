package proyecto_poo_g07;

public class GestionProyectos {
    private Proyecto[] proyectos;
    private int cantidad;

    public GestionProyectos(int capacidad) {
        proyectos = new Proyecto[capacidad];
        cantidad = 0;
    }

    public String registrarProyecto(Proyecto proyecto) {
        String error = validar(proyecto, -1);
        if (!error.equals("")) {
            return error;
        }
        if (cantidad == proyectos.length) {
            return "No queda espacio en el arreglo.";
        }
        proyectos[cantidad] = proyecto;
        cantidad++;
        return "Proyecto registrado correctamente.";
    }

    public String modificarProyecto(String clave, Proyecto datosNuevos) {
        int posicion = buscar(clave);
        if (posicion == -1) {
            return "No se encontró el registro.";
        }
        String error = validar(datosNuevos, posicion);
        if (!error.equals("")) {
            return error;
        }
        Proyecto anterior = proyectos[posicion];
        if (!anterior.getCodigo().equals(datosNuevos.getCodigo())) {
            return "Conserva el código para mantener los vínculos con el catálogo y la obra.";
        }
        for (UnidadInmobiliaria unidad : anterior.getUnidades().listarUnidades()) {
            if (unidad.getPiso() > datosNuevos.getCantidadPisos()) {
                return "Hay unidades en pisos superiores al nuevo límite.";
            }
        }
        anterior.copiarDatos(datosNuevos);
        return "Proyecto modificado correctamente.";
    }

    public String eliminarProyecto(String clave) {
        int posicion = buscar(clave);
        if (posicion == -1) {
            return "No se encontró el registro.";
        }
        if (proyectos[posicion].getUnidades().listarUnidades().length > 0) {
            return "Retira primero las unidades del proyecto.";
        }
        for (int i = posicion; i < cantidad - 1; i++) {
            proyectos[i] = proyectos[i + 1];
        }
        cantidad--;
        proyectos[cantidad] = null;
        return "Proyecto eliminado correctamente.";
    }

    public Proyecto[] listarProyectos() {
        Proyecto[] lista = new Proyecto[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = proyectos[i];
        }
        return lista;
    }

    private int buscar(String clave) {
        for (int i = 0; i < cantidad; i++) {
            if (proyectos[i].getCodigo().trim().equals(clave.trim())) {
                return i;
            }
        }
        return -1;
    }

    private String validar(Proyecto proyecto, int posicionActual) {
        if (proyecto.getCodigo().trim().equals("") || proyecto.getNombre().trim().equals("")
                || proyecto.getDireccion().trim().equals("") || proyecto.getDistrito().trim().equals("")
                || proyecto.getFechaEntrega().trim().equals("")
                || proyecto.getCantidadTorres() < 1 || proyecto.getCantidadPisos() < 1) {
            return "Completa los datos del proyecto.";
        }

        for (int i = 0; i < cantidad; i++) {
            if (i != posicionActual) {
                if (proyectos[i].getCodigo().trim().equals(proyecto.getCodigo().trim())) {
                    return "Ya existe un registro con ese dato.";
                }
            }
        }
        return "";
    }
}
