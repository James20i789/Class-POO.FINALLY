package pe.edu.upeu.modelos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Reserva(int id, int clienteId, LocalDate fecha, String plato, BigDecimal precio) {
    public Reserva {
        Validacion.id(id);
        Validacion.id(clienteId);
        Objects.requireNonNull(fecha, "La fecha de reserva es obligatoria.");
        plato = Validacion.texto(plato, "plato");
        precio = Validacion.importe(precio, "precio");
    }
}
