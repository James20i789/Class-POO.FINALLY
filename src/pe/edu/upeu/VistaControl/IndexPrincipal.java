package pe.edu.upeu.VistaControl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import pe.edu.upeu.implementacion.ClienteImpl;
import pe.edu.upeu.implementacion.TrabajadorImpl;
import pe.edu.upeu.interfaces.IRegistro;
import pe.edu.upeu.interfaces.IReserva;
import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.modelos.Cliente;
import pe.edu.upeu.modelos.Persona;
import pe.edu.upeu.modelos.Reserva;
import pe.edu.upeu.modelos.TipoDocumento;
import pe.edu.upeu.modelos.Trabajador;

public final class IndexPrincipal {
    private final Lectura leer = new Lectura();
    private final ClienteImpl clientes = new ClienteImpl();
    private final ITrabajador trabajadores = new TrabajadorImpl();
    private final IReserva reservas = clientes.reservas();

    public void inicio() {
        try {
            menuPrincipal();
        } catch (Lectura.FinDeEntrada fin) {
            System.out.println("\nFin de la entrada.");
        }
        System.out.println("Saliendo del sistema...");
    }

    private void menuPrincipal() {
        while (true) {
            System.out.println("""

                    === Menú principal ===
                    1. Clientes
                    2. Trabajadores
                    3. Reservas
                    4. Salir""");
            switch (leer.opcion(4)) {
                case 1 -> menuRegistro("Clientes", clientes, this::leerCliente, this::mostrarCliente);
                case 2 -> menuRegistro("Trabajadores", trabajadores, this::leerTrabajador, this::mostrarTrabajador);
                case 3 -> menuRegistro("Reservas", reservas, this::leerReserva, this::mostrarReserva);
                case 4 -> {
                    return;
                }
            }
        }
    }

    private <T> void menuRegistro(String titulo, IRegistro<T> registros,
                                  IntFunction<T> leerDatos, Consumer<T> mostrar) {
        while (true) {
            System.out.println("\n=== " + titulo + " ===");
            System.out.println("""
                    1. Agregar
                    2. Listar
                    3. Eliminar
                    4. Editar
                    5. Volver
                    6. Buscar por ID""");
            int opcion = leer.opcion(6);
            try {
                switch (opcion) {
                    case 1 -> agregar(registros, leerDatos);
                    case 2 -> listar(registros, mostrar);
                    case 3 -> {
                        int id = leer.id("ID a eliminar");
                        registros.eliminar(id);
                        System.out.println("Registro eliminado (ID " + id + ").");
                    }
                    case 4 -> editar(registros, leerDatos);
                    case 5 -> {
                        return;
                    }
                    case 6 -> mostrar.accept(buscar(registros, leer.id("ID a buscar")));
                }
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
    }

    private <T> void agregar(IRegistro<T> registros, IntFunction<T> leerDatos) {
        int id = leer.id("ID del nuevo registro");
        if (registros.buscarPorId(id).isPresent()) {
            throw new IllegalArgumentException("Ya existe un registro con ID " + id + ".");
        }
        registros.agregar(leerDatos.apply(id));
        System.out.println("Registro agregado (ID " + id + ").");
    }

    private <T> void editar(IRegistro<T> registros, IntFunction<T> leerDatos) {
        int id = leer.id("ID a editar");
        buscar(registros, id);
        registros.editar(id, leerDatos.apply(id));
        System.out.println("Registro actualizado (ID " + id + ").");
    }

    private <T> T buscar(IRegistro<T> registros, int id) {
        return registros.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe un registro con ID " + id + "."));
    }

    private <T> void listar(IRegistro<T> registros, Consumer<T> mostrar) {
        List<T> lista = registros.listar();
        if (lista.isEmpty()) {
            System.out.println("No hay registros.");
        }
        lista.forEach(mostrar);
    }

    private Cliente leerCliente(int id) {
        String nombre = leer.texto("Nombre");
        String apellido = leer.texto("Apellidos");
        TipoDocumento tipo = new TipoDocumento(leer.texto("Tipo de documento"));
        String documento = leer.texto("Número de documento");
        String contacto = leer.texto("Contacto");
        String categoria = leer.texto("Tipo de cliente");
        return new Cliente(id, nombre, apellido, tipo, documento, contacto, categoria);
    }

    private Trabajador leerTrabajador(int id) {
        String nombre = leer.texto("Nombre");
        String apellido = leer.texto("Apellidos");
        TipoDocumento tipo = new TipoDocumento(leer.texto("Tipo de documento"));
        String documento = leer.texto("Número de documento");
        BigDecimal salario = leer.importe("Salario");
        String seguro = leer.texto("Seguro");
        String area = leer.texto("Área de trabajo");
        String cargo = leer.texto("Cargo");
        return new Trabajador(id, nombre, apellido, tipo, documento, salario, seguro, area, cargo);
    }

    private Reserva leerReserva(int id) {
        int clienteId = leer.id("ID del cliente");
        if (clientes.buscarPorId(clienteId).isEmpty()) {
            throw new IllegalArgumentException("No existe un cliente con ID " + clienteId + ".");
        }
        LocalDate fecha = leer.fecha();
        String plato = leer.texto("Plato");
        BigDecimal precio = leer.importe("Precio");
        return new Reserva(id, clienteId, fecha, plato, precio);
    }

    private void mostrarPersona(Persona persona) {
        System.out.printf("%nID: %d%nNombre: %s%nDocumento: %s %s%n", persona.id(), persona.nombreCompleto(),
                persona.tipoDocumento().descripcion(), persona.numeroDocumento());
    }

    private void mostrarCliente(Cliente cliente) {
        mostrarPersona(cliente);
        System.out.printf("Contacto: %s%nTipo de cliente: %s%n", cliente.contacto(), cliente.tipo());
    }

    private void mostrarTrabajador(Trabajador trabajador) {
        mostrarPersona(trabajador);
        System.out.printf("Salario: %s%nSeguro: %s%nÁrea de trabajo: %s%nCargo: %s%n",
                trabajador.salario().toPlainString(), trabajador.seguro(), trabajador.area(), trabajador.cargo());
    }

    private void mostrarReserva(Reserva reserva) {
        Cliente cliente = clientes.buscarPorId(reserva.clienteId()).orElseThrow();
        System.out.printf("%nID: %d%nCliente: %s (ID %d)%nFecha: %s%nPlato: %s%nPrecio: %s%n",
                reserva.id(), cliente.nombreCompleto(), cliente.id(), reserva.fecha(), reserva.plato(),
                reserva.precio().toPlainString());
    }
}
