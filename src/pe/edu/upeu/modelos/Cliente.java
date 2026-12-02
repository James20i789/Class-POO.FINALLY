package pe.edu.upeu.modelos;

public final class Cliente extends Persona {
    private final String contacto;
    private final String tipo;

    public Cliente(int id, String nombre, String apellido, TipoDocumento tipoDocumento,
                   String numeroDocumento, String contacto, String tipo) {
        super(id, nombre, apellido, tipoDocumento, numeroDocumento);
        this.contacto = Validacion.texto(contacto, "contacto");
        this.tipo = Validacion.texto(tipo, "tipo de cliente");
    }

    public String contacto() {
        return contacto;
    }

    public String tipo() {
        return tipo;
    }
}
