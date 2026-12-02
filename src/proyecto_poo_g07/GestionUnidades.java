package proyecto_poo_g07;

public class GestionUnidades {
    private UnidadInmobiliaria[] unidades;
    private int cantidad;

    public GestionUnidades(int capacidad) {
        unidades = new UnidadInmobiliaria[capacidad];
        cantidad = 0;
    }

    public String registrarUnidadInmobiliaria(UnidadInmobiliaria unidadInmobiliaria) {
        String error = validar(unidadInmobiliaria, -1);
        if (!error.equals("")) {
            return error;
        }
        if (cantidad == unidades.length) {
            return "No queda espacio en el arreglo.";
        }
        unidades[cantidad] = unidadInmobiliaria;
        cantidad++;
        return "UnidadInmobiliaria registrado correctamente.";
    }

    public String modificarUnidadInmobiliaria(String clave, UnidadInmobiliaria datosNuevos) {
        int posicion = buscar(clave);
        if (posicion == -1) {
            return "No se encontró el registro.";
        }
        String error = validar(datosNuevos, posicion);
        if (!error.equals("")) {
            return error;
        }
        if (!unidades[posicion].getEstado().equals("Disponible")) {
            return "Solo se puede modificar una unidad disponible.";
        }
        unidades[posicion] = datosNuevos;
        return "UnidadInmobiliaria modificado correctamente.";
    }

    public String eliminarUnidadInmobiliaria(String clave) {
        int posicion = buscar(clave);
        if (posicion == -1) {
            return "No se encontró el registro.";
        }
        if (!unidades[posicion].getEstado().equals("Disponible")) {
            return "Solo se puede eliminar una unidad disponible.";
        }
        for (int i = posicion; i < cantidad - 1; i++) {
            unidades[i] = unidades[i + 1];
        }
        cantidad--;
        unidades[cantidad] = null;
        return "UnidadInmobiliaria eliminado correctamente.";
    }

    public UnidadInmobiliaria[] listarUnidades() {
        UnidadInmobiliaria[] lista = new UnidadInmobiliaria[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = unidades[i];
        }
        return lista;
    }

    private int buscar(String clave) {
        for (int i = 0; i < cantidad; i++) {
            if (unidades[i].getCodigo().trim().equals(clave.trim())) {
                return i;
            }
        }
        return -1;
    }

    private String validar(UnidadInmobiliaria unidadInmobiliaria, int posicionActual) {
        if (unidadInmobiliaria.getCodigo().trim().equals("")
                || unidadInmobiliaria.getTorre().trim().equals("")
                || !Double.isFinite(unidadInmobiliaria.getAreaTechada())
                || !Double.isFinite(unidadInmobiliaria.getAreaLibre())
                || !Double.isFinite(unidadInmobiliaria.getPrecioBasePorMetroCuadrado())
                || unidadInmobiliaria.getPiso() < 1 || unidadInmobiliaria.getAreaTechada() <= 0
                || unidadInmobiliaria.getAreaLibre() < 0 || unidadInmobiliaria.getDormitorios() < 0
                || unidadInmobiliaria.getPrecioBasePorMetroCuadrado() <= 0) {
            return "Revisa los datos de la unidad.";
        }
        if (!unidadInmobiliaria.getVista().equals("Exterior")
                && !unidadInmobiliaria.getVista().equals("Interior")) {
            return "Selecciona una vista válida.";
        }

        for (int i = 0; i < cantidad; i++) {
            if (i != posicionActual) {
                if (unidades[i].getCodigo().trim().equals(unidadInmobiliaria.getCodigo().trim())) {
                    return "Ya existe un registro con ese dato.";
                }
            }
        }
        return "";
    }
}
