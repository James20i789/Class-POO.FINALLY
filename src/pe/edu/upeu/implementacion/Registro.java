package pe.edu.upeu.implementacion;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.ToIntFunction;
import pe.edu.upeu.interfaces.IRegistro;

abstract class Registro<T> implements IRegistro<T> {
    private final Map<Integer, T> registros = new LinkedHashMap<>();
    private final ToIntFunction<T> obtenerId;
    private final String entidad;

    Registro(ToIntFunction<T> obtenerId, String entidad) {
        this.obtenerId = obtenerId;
        this.entidad = entidad;
    }

    @Override
    public void agregar(T datos) {
        int id = obtenerId.applyAsInt(datos);
        if (registros.putIfAbsent(id, datos) != null) {
            throw new IllegalArgumentException("Ya existe un registro de " + entidad + " con ID " + id + ".");
        }
    }

    @Override
    public List<T> listar() {
        return List.copyOf(registros.values());
    }

    @Override
    public void eliminar(int id) {
        if (registros.remove(id) == null) {
            throw inexistente(id);
        }
    }

    @Override
    public void editar(int id, T datos) {
        if (obtenerId.applyAsInt(datos) != id) {
            throw new IllegalArgumentException("El ID del registro no se puede cambiar.");
        }
        if (registros.replace(id, datos) == null) {
            throw inexistente(id);
        }
    }

    @Override
    public Optional<T> buscarPorId(int id) {
        return Optional.ofNullable(registros.get(id));
    }

    private IllegalArgumentException inexistente(int id) {
        return new IllegalArgumentException("No existe un registro de " + entidad + " con ID " + id + ".");
    }
}
