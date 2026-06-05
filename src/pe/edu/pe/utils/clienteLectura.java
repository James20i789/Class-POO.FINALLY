/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.pe.utils;

import pe.edu.upeu.implementación.ClienteImpl;
import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.modelos.cliente;
import pe.edu.upeu.modelos.tipoDocumento;

/**
 *
 * @JK JAMES RIOS
 */
public class clienteLectura {

    static Lectura leer = new Lectura();

    static ICliente crudImpl = new ClienteImpl();

    // AGREGAR - CLIENTE
    public void leerAgregarCliente() {
        cliente cl = new cliente();
        tipoDocumento tp = new tipoDocumento();

        System.out.println("\n <<< |AGREGAR - CLIENTE| ");
        System.out.print(" <<< ID - Cliente:");
        cl.setIdpersona(leer.entero());

        System.out.print(" <<< NOMBRE: ");
        cl.setNombre(leer.cadena());

        System.out.print(" <<< APELLIDOS: ");
        cl.setApellido(leer.cadena());

        System.out.print(" <<< TIPO DOCUMENTO: ");
        tp.setDescripcion(leer.cadena());
        cl.settDocumento(tp);

        System.out.print(" <<< NÚMERO DOCUMENTO: ");
        cl.setNumero_documento(leer.cadena());

        System.out.print(" <<< INFO CONTACTO: ");
        cl.setInfocontacto(leer.cadena());

        System.out.print(" <<< TIPO CLIENTE: ");
        cl.setTipocliente(leer.cadena());

        //Enviando los datos a la logica del negocio
        crudImpl.agregar(cl);

    }

    // LISTAR - CLIENTE
    public void leerListaCLiente() {
        crudImpl.listar();

    }

    // ELIMINAR - CLIENTE
    public void leerEliminarCliente() {
        leerListaCLiente();
        System.out.println(" |INGRESE EL ID A ELIMINAR| ");
        int id = leer.entero();
        crudImpl.eliminar(id);

    }

    // EDITAR - CLIENTE
    public void leerEditarCliente() {
        cliente cl = new cliente();
        tipoDocumento tp = new tipoDocumento();

        System.out.println("\n<<< |EDITAR UN CLIENTE| ");

        System.out.println(" |Ingrese el ID a editar| ");
        int id = leer.entero();

        cl = crudImpl.buscarPorId(id);

        if (cl != null) {
            System.out.print(" <<< |NOMBRE EDITADO| ");
            cl.setNombre(leer.cadena());

            System.out.print(" <<< |APELLIDO EDITADO| ");
            cl.setApellido(leer.cadena());

            System.out.print(" <<< |TIPO DOCUMENTO EDITADO| ");
            tp.setDescripcion(leer.cadena());
            cl.settDocumento(tp);

            System.out.print(" <<< |NÚMERO DOCUMENTO EDITADO| ");
            cl.setNumero_documento(leer.cadena());

            System.out.print(" <<< |INFO CONTACTO EDITADO| ");
            cl.setInfocontacto(leer.cadena());

            System.out.print(" <<< |TIPO CLIENTE EDITADO| ");
            cl.setTipocliente(leer.cadena());

            //Enviando los datos a la logica del negocio
            crudImpl.editar(id, cl);
        } else {
            System.out.println(" |ERROR|  No existe el ID ingresado ");
        }

    }

}
