package pe.edu.upeu.modelos;

import java.math.BigDecimal;

public final class Trabajador extends Persona {
    private final BigDecimal salario;
    private final String seguro;
    private final String area;
    private final String cargo;

    public Trabajador(int id, String nombre, String apellido, TipoDocumento tipoDocumento,
                      String numeroDocumento, BigDecimal salario, String seguro, String area,
                      String cargo) {
        super(id, nombre, apellido, tipoDocumento, numeroDocumento);
        this.salario = Validacion.importe(salario, "salario");
        this.seguro = Validacion.texto(seguro, "seguro");
        this.area = Validacion.texto(area, "área de trabajo");
        this.cargo = Validacion.texto(cargo, "cargo");
    }

    public BigDecimal salario() {
        return salario;
    }

    public String seguro() {
        return seguro;
    }

    public String area() {
        return area;
    }

    public String cargo() {
        return cargo;
    }
}
