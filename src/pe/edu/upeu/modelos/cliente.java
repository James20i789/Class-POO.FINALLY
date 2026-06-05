/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.modelos;

/**
 *
 * @JK JAMES RIOS
 */
public class cliente extends persona {

    // CLASE HIJO - PADRE.PERSONA - TRABAJADOR
    private String infocontacto;
    private String tipocliente;

    public cliente() {
    }

    public cliente(String infocontacto, String tipocliente) {
        this.infocontacto = infocontacto;
        this.tipocliente = tipocliente;
    }

    public cliente(String infocontacto, String tipocliente, int idpersona, String nombre, String apellido, tipoDocumento tDocumento, String numero_documento) {
        super(idpersona, nombre, apellido, tDocumento, numero_documento);
        this.infocontacto = infocontacto;
        this.tipocliente = tipocliente;
    }
    
    // GETTERS AND SETTERS - CLIENTE
    public String getInfocontacto() {
        return infocontacto;
    }

    public void setInfocontacto(String infocontacto) {
        this.infocontacto = infocontacto;
    }

    public String getTipocliente() {
        return tipocliente;
    }

    public void setTipocliente(String tipocliente) {
        this.tipocliente = tipocliente;
    }

    @Override
    public void mostrarInfo(persona p) {
        super.mostrarInfo(p);
        System.out.println("---Cliente---");
        System.out.println("ID_Cliente:" + p.getIdpersona()
                + "\nNombre:" + p.getNombre()
                + "\nApellidos:" + p.getApellido()
                + "\nTipo Doc: " + p.gettDocumento().getDescripcion()
                + "\nNumero: " + p.getNumero_documento());

    }

}
