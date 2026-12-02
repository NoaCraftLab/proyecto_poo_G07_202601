package proyecto_poo_g07;

public class MainTest {
    public static void main(String[] args) {
        GestionEmpleados empleados = new GestionEmpleados(5);
        Empleado ana = new Empleado("01234567", "Ana", "Torres", "atorres", "clave", "Administrador");
        Empleado luis = new IngenieroResidente("12345678", "Luis", "Rojas", "lrojas", "clave", "123456", "P001");
        print(empleados.registrarEmpleado(ana));
        print(empleados.registrarEmpleado(luis));
        print(empleados.registrarEmpleado(ana));
        print(empleados.modificarEmpleado("01234567",
                new Empleado("01234567", "Ana María", "Torres", "atorres", "clave", "Administrador")));
        print(empleados.eliminarEmpleado("12345678"));

        GestionProyectos proyectos = new GestionProyectos(5);
        Proyecto proyecto = new Proyecto("P001", "Los Jardines", "Av. Lima 100", "Surco", 2, 8, "30/06/2027");
        print(proyectos.registrarProyecto(proyecto));
        print(proyecto.getUnidades().registrarUnidadInmobiliaria(
                new Flat("B-403", "B", 4, 80, 0, 3, "Exterior", 4000)));
        print(proyecto.getUnidades().registrarUnidadInmobiliaria(
                new Flat("B-503", "B", 5, 80, 0, 3, "Exterior", 4000)));
        for (UnidadInmobiliaria unidad : proyecto.getUnidades().listarUnidades()) {
            print(unidad.getCodigo() + " - S/ " + unidad.calcularPrecio());
        }

        GestionClientes clientes = new GestionClientes(5);
        Cliente cliente = new Cliente("22222222", "Eva", "Díaz", "Soltera", "",
                "999999999", "eva@example.com", 8000, new Contado());
        print(clientes.registrarCliente(cliente));
        print("Precio al contado: " + cliente.getModalidad().calcularPrecio(320000));
    }

    private static void print(String mensaje) {
        System.out.println(mensaje);
    }
}
