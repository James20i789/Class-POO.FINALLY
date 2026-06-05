/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.edu.upeu.interfaces;

import pe.edu.upeu.modelos.reserva;

/**
 *
 * @JK JAMES RIOS
 */
public interface IReserva {

    // ATRIBUTOS - INTERFAZ RESERVA
    public void agregar(reserva r);

    public void listar();

    public void eliminar(int id);

    public void editar(int id, reserva r);

    public reserva buscarPorId(int id);

}
