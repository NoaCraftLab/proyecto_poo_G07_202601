package proyecto_poo_g07;

public class GestionEmpleados {

    private Empleado[] empleados;
    private int cantidad;

    public GestionEmpleados(int capacidad) {
        empleados = new Empleado[capacidad];
        cantidad = 0;
    }

    public String registrarEmpleado(Empleado empleado) {
        if (cantidad == empleados.length) {
            return "No hay espacio para registrar más empleados.";
        }

        String error = validarEmpleado(empleado, -1);
        if (!error.equals("")) {
            return error;
        }

        empleados[cantidad] = empleado;
        cantidad++;
        return "Empleado registrado correctamente.";
    }

    public String modificarEmpleado(String dniActual, Empleado datosNuevos) {
        int posicion = buscarPorDni(dniActual);

        if (posicion == -1) {
            return "No se encontró el empleado.";
        }

        String error = validarEmpleado(datosNuevos, posicion);
        if (!error.equals("")) {
            return error;
        }

        empleados[posicion] = datosNuevos;
        return "Empleado modificado correctamente.";
    }

    public String eliminarEmpleado(String dni) {
        int posicion = buscarPorDni(dni);

        if (posicion == -1) {
            return "No se encontró el empleado.";
        }

        for (int i = posicion; i < cantidad - 1; i++) {
            empleados[i] = empleados[i + 1];
        }

        cantidad--;
        empleados[cantidad] = null;
        return "Empleado eliminado correctamente.";
    }

    public Empleado[] listarEmpleados() {
        Empleado[] lista = new Empleado[cantidad];

        for (int i = 0; i < cantidad; i++) {
            lista[i] = empleados[i];
        }

        return lista;
    }

    private int buscarPorDni(String dni) {
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getDni().equals(dni)) {
                return i;
            }
        }

        return -1;
    }

    private String validarEmpleado(Empleado empleado, int posicionActual) {
        if (empleado.getDni().trim().equals("")
                || empleado.getNombres().trim().equals("")
                || empleado.getApellidos().trim().equals("")
                || empleado.getUsuario().trim().equals("")
                || empleado.getContrasena().trim().equals("")) {
            return "Completa todos los campos obligatorios.";
        }

        String rol = empleado.getRol();

        if (empleado instanceof IngenieroResidente) {
            IngenieroResidente ingeniero = (IngenieroResidente) empleado;

            if (!rol.equals("Ingeniero Residente")) {
                return "El rol debe ser Ingeniero Residente.";
            }

            if (ingeniero.getCip().trim().equals("")
                    || ingeniero.getCodigoProyectoAsignado().trim().equals("")) {
                return "El ingeniero residente requiere CIP y proyecto asignado.";
            }
        } else if (rol.equals("Ingeniero Residente")) {
            return "Registra al ingeniero con su CIP y proyecto.";
        } else if (!rol.equals("Administrador")
                && !rol.equals("Asesor Inmobiliario")) {
            return "Selecciona un rol válido.";
        }

        for (int i = 0; i < cantidad; i++) {
            if (i != posicionActual) {
                if (empleados[i].getDni().trim().equals(empleado.getDni().trim())) {
                    return "Ya existe un empleado con ese DNI.";
                }

                if (empleados[i].getUsuario().trim()
                        .equalsIgnoreCase(empleado.getUsuario().trim())) {
                    return "Ya existe un empleado con ese usuario.";
                }
            }
        }

        return "";
    }
}