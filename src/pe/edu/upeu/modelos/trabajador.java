/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.modelos;

/**
 *
 * @JK JAMES RIOS
 */
public class trabajador extends persona {

    // CLASE HIJO - PADRE.PERSONA - TRABAJADOR
    private double salario;
    private String seguro;
    private String area_trabajo;
    private String cargo;

    public trabajador() {
    }

    public trabajador(double salario, String seguro, String area_trabajo, String cargo) {
        this.salario = salario;
        this.seguro = seguro;
        this.area_trabajo = area_trabajo;
        this.cargo = cargo;
    }

    public trabajador(double salario, String seguro, String area_trabajo, String cargo, int idpersona, String nombre, String apellido, tipoDocumento tDocumento, String numero_documento) {
        super(idpersona, nombre, apellido, tDocumento, numero_documento);
        this.salario = salario;
        this.seguro = seguro;
        this.area_trabajo = area_trabajo;
        this.cargo = cargo;
    }
    
    // GETTER AND SETTTER - TRABAJADOR
    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getSeguro() {
        return seguro;
    }

    public void setSeguro(String seguro) {
        this.seguro = seguro;
    }

    public String getArea_trabajo() {
        return area_trabajo;
    }

    public void setArea_trabajo(String area_trabajo) {
        this.area_trabajo = area_trabajo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public void mostrarInfo(persona p) {
        super.mostrarInfo(p);
        System.out.println("---Trabajador---");
        System.out.println("ID_Trabajador:" + p.getIdpersona()
                + "\nNombre:" + p.getNombre()
                + "\nApellidos:" + p.getApellido()
                + "\nTipo Doc: " + p.gettDocumento().getDescripcion()
                + "\nNumero: " + p.getNumero_documento());

    }

}
