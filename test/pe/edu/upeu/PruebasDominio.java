package pe.edu.upeu;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import pe.edu.upeu.implementacion.ClienteImpl;
import pe.edu.upeu.implementacion.TrabajadorImpl;
import pe.edu.upeu.interfaces.IReserva;
import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.modelos.Cliente;
import pe.edu.upeu.modelos.Reserva;
import pe.edu.upeu.modelos.TipoDocumento;
import pe.edu.upeu.modelos.Trabajador;

public final class PruebasDominio {
    private static final TipoDocumento DNI = new TipoDocumento("DNI");
    private static final LocalDate FECHA = LocalDate.of(2028, 2, 29);

    public static void main(String[] args) {
        clientesYReservas();
        trabajadores();
        validacion();
        System.out.println("Pruebas de dominio correctas.");
    }

    private static void clientesYReservas() {
        ClienteImpl clientes = new ClienteImpl();
        IReserva reservas = clientes.reservas();
        Cliente ana = cliente(1, "Ana");
        Cliente luis = cliente(2, "Luis");
        clientes.agregar(ana);
        clientes.agregar(luis);
        rechazar(() -> clientes.agregar(cliente(1, "Duplicado")));
        comprobar(clientes.listar().equals(List.of(ana, luis)), "Alta duplicada o lista desordenada");

        Reserva primera = reserva(10, 1, "Ají de gallina");
        Reserva segunda = reserva(11, 1, "Causa");
        rechazar(() -> reservas.agregar(reserva(10, 99, "Ají de gallina")));
        comprobar(reservas.listar().isEmpty(), "Se creó una reserva sin cliente válido");
        reservas.agregar(primera);
        reservas.agregar(segunda);
        rechazar(() -> reservas.agregar(reserva(10, 2, "Duplicado")));
        rechazar(() -> reservas.editar(10, reserva(10, 99, "Sin cliente")));
        rechazar(() -> reservas.editar(10, reserva(11, 1, "ID cambiado")));
        rechazar(() -> reservas.editar(99, reserva(99, 1, "Sin registro")));
        comprobar(reservas.listar().equals(List.of(primera, segunda)), "Edición rechazada alteró las reservas");

        rechazar(() -> clientes.editar(1, cliente(2, "ID cambiado")));
        rechazar(() -> clientes.editar(99, cliente(99, "Inexistente")));
        rechazar(() -> clientes.eliminar(1));
        Cliente editado = cliente(1, "Ana María");
        clientes.editar(1, editado);
        comprobar(clientes.listar().equals(List.of(editado, luis)), "La edición no conservó el orden");
        comprobar(clientes.buscarPorId(primera.clienteId()).orElseThrow() == editado,
                "La reserva dejó de resolver su cliente al editarlo");

        Reserva reasignada = reserva(10, 2, "Arroz con pollo");
        reservas.editar(10, reasignada);
        comprobar(reservas.listar().equals(List.of(reasignada, segunda)), "La edición duplicó la reserva");
        rechazar(() -> clientes.eliminar(1));
        reservas.eliminar(11);
        clientes.eliminar(1);
        rechazar(() -> clientes.eliminar(1));
        rechazar(() -> clientes.eliminar(2));
        reservas.eliminar(10);
        clientes.eliminar(2);
        comprobar(clientes.listar().isEmpty() && reservas.listar().isEmpty(), "Quedaron registros sin borrar");
        comprobar(new ClienteImpl().reservas().listar().isEmpty(), "Las sesiones comparten registros");
    }

    private static void trabajadores() {
        ITrabajador trabajadores = new TrabajadorImpl();
        Trabajador inicial = trabajador(1, "Cocina", new BigDecimal("1290"));
        trabajadores.agregar(inicial);
        rechazar(() -> trabajadores.agregar(inicial));
        rechazar(() -> trabajadores.editar(1, trabajador(2, "Caja", BigDecimal.ZERO)));
        rechazar(() -> trabajadores.editar(2, trabajador(2, "Caja", BigDecimal.ZERO)));
        Trabajador editado = trabajador(1, "Caja", new BigDecimal("1400.5"));
        trabajadores.editar(1, editado);
        comprobar(trabajadores.listar().equals(List.of(editado)), "La edición no se guardó o duplicó el ID");
        comprobar(trabajadores.buscarPorId(1).orElseThrow().salario().toPlainString().equals("1400.50"),
                "El salario no se conservó como decimal");
        comprobar(new TrabajadorImpl().listar().isEmpty(), "Los trabajadores de otras instancias son visibles");
        trabajadores.eliminar(1);
        comprobar(trabajadores.buscarPorId(1).isEmpty(), "No se eliminó al trabajador");
        rechazar(() -> trabajadores.eliminar(1));
    }

    private static void validacion() {
        rechazar(() -> cliente(0, "Ana"));
        rechazar(() -> cliente(1, " "));
        rechazar(() -> new TipoDocumento(" "));
        rechazar(() -> trabajador(1, "Caja", new BigDecimal("-0.01")));
        rechazar(() -> new Reserva(1, 0, FECHA, "Lomo", BigDecimal.ONE));
        rechazar(() -> new Reserva(1, 1, FECHA, "Lomo", new BigDecimal("0.001")));
        comprobar(reserva(1, 1, "Lomo").precio().toPlainString().equals("12.50"),
                "El precio no se conservó con dos decimales");
    }

    private static Cliente cliente(int id, String nombre) {
        return new Cliente(id, nombre, "Ríos", DNI, "00123456", "contacto", "Frecuente");
    }

    private static Reserva reserva(int id, int clienteId, String plato) {
        return new Reserva(id, clienteId, FECHA, plato, new BigDecimal("12.5"));
    }

    private static Trabajador trabajador(int id, String area, BigDecimal salario) {
        return new Trabajador(id, "Camila", "Ríos", DNI, "00000001", salario, "Sí", area, "Asistente");
    }

    private static void rechazar(Runnable operacion) {
        try {
            operacion.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError("La operación inválida se aceptó");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
