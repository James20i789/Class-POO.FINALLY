package pe.edu.upeu.implementacion;

import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.interfaces.IReserva;
import pe.edu.upeu.modelos.Cliente;

public final class ClienteImpl extends Registro<Cliente> implements ICliente {
    private final ReservaImpl reservas = new ReservaImpl(this);

    public ClienteImpl() {
        super(Cliente::id, "cliente");
    }

    public IReserva reservas() {
        return reservas;
    }

    @Override
    public void eliminar(int id) {
        if (reservas.tieneReservas(id)) {
            throw new IllegalArgumentException("El cliente con ID " + id
                    + " tiene reservas asociadas. Reasígnalas o elimínalas primero.");
        }
        super.eliminar(id);
    }
}
