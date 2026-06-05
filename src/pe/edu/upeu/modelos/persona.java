/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.modelos;

/**
 *
 * @JK JAMES RIOS
 */
public class persona {
    
    // CLASE PADRE - PERSONA
    private int idpersona;
    private String nombre;
    private String apellido;
    private tipoDocumento tDocumento;
    private String numero_documento;

    public persona() {
    }

    public persona(int idpersona, String nombre, String apellido, tipoDocumento tDocumento, String numero_documento) {
        this.idpersona = idpersona;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tDocumento = tDocumento;
        this.numero_documento = numero_documento;
    }
    
    // GETTERS AND SETTERS - PERSONA
    public int getIdpersona() {
        return idpersona;
    }

    public void setIdpersona(int idpersona) {
        this.idpersona = idpersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public tipoDocumento gettDocumento() {
        return tDocumento;
    }

    public void settDocumento(tipoDocumento tDocumento) {
        this.tDocumento = tDocumento;
    }

    public String getNumero_documento() {
        return numero_documento;
    }

    public void setNumero_documento(String numero_documento) {
        this.numero_documento = numero_documento;
    }

    //metodo polimorfico
    public void mostrarInfo(persona p) {
        System.out.println("***Informacion personal***");
    }

}
