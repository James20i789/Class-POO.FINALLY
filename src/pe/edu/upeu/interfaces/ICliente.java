/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.edu.upeu.interfaces;

import pe.edu.upeu.modelos.cliente;

public interface ICliente {

    // ATRIBUTOS  - INTERFAZ CLIENTE
    public void agregar(cliente c);

    public void listar();

    public void eliminar(int id);

    public void editar(int id, cliente c);

    public cliente buscarPorId(int id);

}
