/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.VistaControl;

import pe.edu.pe.utils.Lectura;
import pe.edu.pe.utils.Utilitarios;
import pe.edu.pe.utils.trabajadorLectura;

/**
 *
 * @JK JAMES RIOS
 */
public class trabajadorINDEX {

    static Lectura leer = new Lectura();
    static trabajadorLectura tr = new trabajadorLectura();
    static Utilitarios u = new Utilitarios();

    // MENÚ.CRUD - TRABAJADOR
    public static void menu() {
        System.out.println("\n=========  |MENU TRABAJADOR|  =========");
        System.out.println("1. <<< |AGREGAR| ");
        System.out.println("2. <<< |LISTAR|  ");
        System.out.println("3. <<< |ELIMINAR| ");
        System.out.println("4. <<< |EDITAR|   ");
        System.out.println("5. <<< |VOLVER|");
        System.out.println("Seleccione una opcion [1-5]:");
    }

    public static void inicioTrabajador() {
        int op;
        do {
            menu();
            op = leer.entero();
            switch (op) {
                case 1 ->
                    tr.leerAgregarTrabajador();
                case 2 ->
                    tr.leerListaTrabajador();
                case 3 ->
                    tr.leerEliminarTrabajador();
                case 4 ->
                    tr.leerEditarTrabajador();
                case 5 ->
                    u.volver();

            }
        } while (op != 5);
    }

}
