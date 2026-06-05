package pe.edu.upeu.modelos;

public class tipoDocumento {
    
    // CLASE IDENTIFIER - TipoDocumento 
    private String descripcion;

    public tipoDocumento() {
    }

    public tipoDocumento(String descripcion) {
        this.descripcion = descripcion;
    }
    
    // GETTER AND SETTER - TipoDocumento
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}
