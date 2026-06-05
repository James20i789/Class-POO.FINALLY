/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.edu.upeu.interfaces;

import pe.edu.upeu.modelos.trabajador;

public interface ITrabajador {
    
    // ATRIBUTOS - INTERFAZ TRABAJADOR
    public void agregar(trabajador t);

    public void listar();

    public void eliminar(int id);

    public void editar(int id, trabajador t);

    public trabajador buscarPorId(int id);
}
