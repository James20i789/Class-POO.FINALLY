package pe.edu.upeu.modelos;

import java.util.Objects;

public abstract class Persona {
    private final int id;
    private final String nombre;
    private final String apellido;
    private final TipoDocumento tipoDocumento;
    private final String numeroDocumento;

    protected Persona(int id, String nombre, String apellido,
                      TipoDocumento tipoDocumento, String numeroDocumento) {
        this.id = Validacion.id(id);
        this.nombre = Validacion.texto(nombre, "nombre");
        this.apellido = Validacion.texto(apellido, "apellidos");
        this.tipoDocumento = Objects.requireNonNull(tipoDocumento, "El tipo de documento es obligatorio.");
        this.numeroDocumento = Validacion.texto(numeroDocumento, "número de documento");
    }

    public final int id() {
        return id;
    }

    public final String nombreCompleto() {
        return nombre + " " + apellido;
    }

    public final TipoDocumento tipoDocumento() {
        return tipoDocumento;
    }

    public final String numeroDocumento() {
        return numeroDocumento;
    }
}
