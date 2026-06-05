/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.modelos;

/**
 *
 * @JK JAMES RIOS
 */
public class reserva {

    // CLASE - RESERVA PEDIDOS
    private int id_reserva;
    private String fecha_reserva;
    private String precio;
    private String nombre_plato;
    private cliente cliente;

    public reserva() {
    }

    public reserva(int id_reserva, String fecha_reserva, String precio, String nombre_plato, cliente cliente) {
        this.id_reserva = id_reserva;
        this.fecha_reserva = fecha_reserva;
        this.precio = precio;
        this.nombre_plato = nombre_plato;
        this.cliente = cliente;
    }
    
    
    // GETTERS AND SETTERS - RESERVA
    public int getId_reserva() {
        return id_reserva;
    }

    public void setId_reserva(int id_reserva) {
        this.id_reserva = id_reserva;
    }

    public String getFecha_reserva() {
        return fecha_reserva;
    }

    public void setFecha_reserva(String fecha_reserva) {
        this.fecha_reserva = fecha_reserva;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getNombre_plato() {
        return nombre_plato;
    }

    public void setNombre_plato(String nombre_plato) {
        this.nombre_plato = nombre_plato;
    }

    public cliente getCliente() {
        return cliente;
    }

    public void setCliente(cliente cliente) {
        this.cliente = cliente;
    }

}
