package pe.edu.upeu.implementacion;

import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.interfaces.IReserva;
import pe.edu.upeu.modelos.Reserva;

final class ReservaImpl extends Registro<Reserva> implements IReserva {
    private final ICliente clientes;

    ReservaImpl(ICliente clientes) {
        super(Reserva::id, "reserva");
        this.clientes = clientes;
    }

    @Override
    public void agregar(Reserva datos) {
        validarCliente(datos.clienteId());
        super.agregar(datos);
    }

    @Override
    public void editar(int id, Reserva datos) {
        validarCliente(datos.clienteId());
        super.editar(id, datos);
    }

    boolean tieneReservas(int clienteId) {
        return listar().stream().anyMatch(reserva -> reserva.clienteId() == clienteId);
    }

    private void validarCliente(int id) {
        if (clientes.buscarPorId(id).isEmpty()) {
            throw new IllegalArgumentException("No existe un cliente con ID " + id + ".");
        }
    }
}
