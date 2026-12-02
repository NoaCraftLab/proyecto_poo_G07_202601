package proyecto_poo_g07;

public class GestionClientes {
    private Cliente[] clientes;
    private int cantidad;

    public GestionClientes(int capacidad) {
        clientes = new Cliente[capacidad];
        cantidad = 0;
    }

    public String registrarCliente(Cliente cliente) {
        String error = validar(cliente, -1);
        if (!error.equals("")) {
            return error;
        }
        if (cantidad == clientes.length) {
            return "No queda espacio en el arreglo.";
        }
        clientes[cantidad] = cliente;
        cantidad++;
        return "Cliente registrado correctamente.";
    }

    public String modificarCliente(String clave, Cliente datosNuevos) {
        int posicion = buscar(clave);
        if (posicion == -1) {
            return "No se encontró el registro.";
        }
        String error = validar(datosNuevos, posicion);
        if (!error.equals("")) {
            return error;
        }
        clientes[posicion] = datosNuevos;
        return "Cliente modificado correctamente.";
    }

    public String eliminarCliente(String clave) {
        int posicion = buscar(clave);
        if (posicion == -1) {
            return "No se encontró el registro.";
        }
        for (int i = posicion; i < cantidad - 1; i++) {
            clientes[i] = clientes[i + 1];
        }
        cantidad--;
        clientes[cantidad] = null;
        return "Cliente eliminado correctamente.";
    }

    public Cliente[] listarClientes() {
        Cliente[] lista = new Cliente[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = clientes[i];
        }
        return lista;
    }

    private int buscar(String clave) {
        for (int i = 0; i < cantidad; i++) {
            if (clientes[i].getDni().trim().equals(clave.trim())) {
                return i;
            }
        }
        return -1;
    }

    private String validar(Cliente cliente, int posicionActual) {
        if (cliente.getDni().trim().equals("") || cliente.getNombres().trim().equals("")
                || cliente.getApellidos().trim().equals("") || cliente.getEstadoCivil().trim().equals("")
                || cliente.getTelefono().trim().equals("") || cliente.getCorreo().trim().equals("")
                || !Double.isFinite(cliente.getIngresoMensual()) || cliente.getIngresoMensual() < 0 || cliente.getModalidad() == null) {
            return "Completa los datos obligatorios del cliente.";
        }
        if (cliente.getEstadoCivil().equalsIgnoreCase("Casado")
                && cliente.getDatosConyuge().trim().equals("")) {
            return "Completa los datos del cónyuge.";
        }

        for (int i = 0; i < cantidad; i++) {
            if (i != posicionActual) {
                if (clientes[i].getDni().trim().equals(cliente.getDni().trim())) {
                    return "Ya existe un registro con ese dato.";
                }
            }
        }
        return "";
    }
}
