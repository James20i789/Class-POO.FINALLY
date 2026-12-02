package pe.edu.upeu.modelos;

public record TipoDocumento(String descripcion) {
    public TipoDocumento {
        descripcion = Validacion.texto(descripcion, "tipo de documento");
    }
}
