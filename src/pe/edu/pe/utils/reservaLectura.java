/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.pe.utils;

import pe.edu.upeu.implementación.ClienteImpl;
import pe.edu.upeu.implementación.ReservaImpl;
import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.interfaces.IReserva;
import pe.edu.upeu.modelos.cliente;
import pe.edu.upeu.modelos.reserva;

/**
 *
 * @JK JAMES RIOS
 */
public class reservaLectura {

    static Lectura leer = new Lectura();
    static IReserva CRUD = new ReservaImpl();
    static ICliente crudCliente = new ClienteImpl();
    
    
    // AGREGAR - RESERVA
    public void leerAgregarReserva() {
        reserva r = new reserva();

        System.out.println("\n <<< |AGREGAR - RESERVA| ");
        System.out.print("--- |BUSCAR CLIENTE| ---");
        int id = leer.entero();
        cliente cl = crudCliente.buscarPorId(id);
        if (cl != null) {
            System.out.println(" CLIENTE:" + cl.getNombre());

        } else {
            System.out.println("|ERROR| No existe el cliente ");
        }
        r.setCliente(cl);

        System.out.print(" <<< |ID - RESERVA| ");
        r.setId_reserva(leer.entero());

        System.out.print(" -- FECHA:");
        r.setFecha_reserva(leer.cadena());

        System.out.print(" -- PLATO:");
        r.setNombre_plato(leer.cadena());

        System.out.print(" -- PRECIO:");
        r.setPrecio(leer.cadena());
        //enviando los datos a la logica del negocio
        CRUD.agregar(r);

    }

    // LISTAR - RESERVA
    public void leerListaReserva() {
        CRUD.listar();

    }

    // ELIMINAR - RESERVA
    public void leerEliminarReserva() {
        leerListaReserva();
        System.out.println(" |INGRESE EL ID A ELIMINAR| ");
        int id = leer.entero();
        CRUD.eliminar(id);

    }

    // EDITAR - RESERVA
    public void leerEditarReserva() {
        reserva r = new reserva();

        System.out.println("\n---- |EDITAR - RESERVA| ----");

        System.out.println(" |INGRESE EL ID - EDITAR| ");
        int id = leer.entero();

        r = CRUD.buscarPorId(id);

        if (r != null) {

            System.out.print(" --- BUSCAR CLIENTE:");
            int idcliente = leer.entero();
            cliente cl = crudCliente.buscarPorId(idcliente);
            if (cl != null) {
                System.out.println(" CLIENTE:" + cl.getNombre());

            } else {
                System.out.println("|ERROR|  No existe el cliente ");
            }
            r.setCliente(cl);

            System.out.print(" << ID - RESERVA:");
            r.setId_reserva(leer.entero());

            System.out.print(" <<< FECHA:");
            r.setFecha_reserva(leer.cadena());

            System.out.print(" <<< PLATO:");
            r.setNombre_plato(leer.cadena());

            System.out.print(" <<< PRECIO:");
            r.setPrecio(leer.cadena());
            //enviando los datos a la logica del negocio
            CRUD.agregar(r);

        } else {
            System.out.println(" |ERROR| No existe el ID ingresado de RESERVACIÓN ");
        }

    }

}
