/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.pe.utils;

import pe.edu.upeu.implementación.TrabajadorImpl;
import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.modelos.tipoDocumento;
import pe.edu.upeu.modelos.trabajador;

/**
 *
 * @JK JAMES RIOS
 */
public class trabajadorLectura {

    static Lectura leer = new Lectura();
    static ITrabajador CRUD = new TrabajadorImpl();

    // AGREGAR - TRABAJADOR
    public void leerAgregarTrabajador() {
        trabajador tr = new trabajador();
        tipoDocumento tp = new tipoDocumento();

        System.out.println("\n<<< |AGREGAR - TRABAJADOR| ");
        System.out.print(" ---- |ID - TRABAJADOR| ---:");
        tr.setIdpersona(leer.entero());

        System.out.print(" <<< NOMBRE:");
        tr.setNombre(leer.cadena());

        System.out.print(" <<< APELLIDOS:");
        tr.setApellido(leer.cadena());

        System.out.print(" << TIPO DOCUMENTO:");
        tp.setDescripcion(leer.cadena());
        tr.settDocumento(tp);

        System.out.print(" <<< NÚMERO DOCUMENTO:");
        tr.setNumero_documento(leer.cadena());

        System.out.print(" <<< SALARIO:");
        tr.setSalario(leer.decimal());

        System.out.print(" <<< SEGURO?:");
        tr.setSeguro(leer.cadena());

        System.out.print(" <<< ÁREA DE TRABAJO:");
        tr.setArea_trabajo(leer.cadena());

        System.out.print(" <<< CARGO:");
        tr.setCargo(leer.cadena());

        //Enviando los datos a la logica del negocio
        CRUD.agregar(tr);

    }

    // LISTAR - TRABAJADOR
    public void leerListaTrabajador() {
        CRUD.listar();

    }

    // ELIMINAR - TRABAJADOR
    public void leerEliminarTrabajador() {
        leerListaTrabajador();
        System.out.println(" |INGRESE EL ID - ELIMINAR| ");
        int id = leer.entero();
        CRUD.eliminar(id);

    }

    // EDITAR - TRABAJADOR
    public void leerEditarTrabajador() {
        trabajador tr = new trabajador();
        tipoDocumento tp = new tipoDocumento();

        System.out.println("\n<<< |AGREGAR - TRABAJADOR| ");
        System.out.print("Ingrese el ID a editar:");
        int id = leer.entero();
        tr = CRUD.buscarPorId(id);

        if (tr != null) {
            System.out.print(" <<< NOMBRE:");
            tr.setNombre(leer.cadena());

            System.out.print(" <<< APELLIDOS:");
            tr.setApellido(leer.cadena());

            System.out.print(" <<< TIPO DOCUMENTO:");
            tp.setDescripcion(leer.cadena());
            tr.settDocumento(tp);

            System.out.print(" <<< NÚMERO DOCUMENTO:");
            tr.setNumero_documento(leer.cadena());

            System.out.print(" <<< SALARIO:");
            tr.setSalario(leer.decimal());

            System.out.print(" <<< SEGURO:");
            tr.setSeguro(leer.cadena());

            System.out.print(" <<< ÁREA DE TRABAJO:");
            tr.setArea_trabajo(leer.cadena());

            System.out.print(" <<< CARGO:");
            tr.setCargo(leer.cadena());

            //Enviando los datos a la logica del negocio
            CRUD.editar(id, tr);
        } else {
            System.out.println(" |ERROR| No existe el ID del trabajador");
        }

    }
}
