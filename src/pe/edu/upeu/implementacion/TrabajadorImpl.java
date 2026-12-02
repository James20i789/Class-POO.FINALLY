package pe.edu.upeu.implementacion;

import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.modelos.Trabajador;

public final class TrabajadorImpl extends Registro<Trabajador> implements ITrabajador {
    public TrabajadorImpl() {
        super(Trabajador::id, "trabajador");
    }
}
