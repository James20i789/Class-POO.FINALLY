package pe.edu.upeu.interfaces;

import java.util.List;
import java.util.Optional;

public interface IRegistro<T> {
    void agregar(T datos);

    List<T> listar();

    void eliminar(int id);

    void editar(int id, T datos);

    Optional<T> buscarPorId(int id);
}
