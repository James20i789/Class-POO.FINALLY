/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.VistaControl;

import pe.edu.pe.utils.Lectura;
import pe.edu.pe.utils.Utilitarios;
import pe.edu.pe.utils.clienteLectura;

public class clienteIndex {

    static Lectura leer = new Lectura();
    static clienteLectura cl = new clienteLectura();
    static Utilitarios u = new Utilitarios();

    // MENÚ.CRUD - CLIENTE
    public static void menu() {
        System.out.println(" \n=========  |MENU CLIENTE|  ========= ");
        System.out.println("1. <<< |AGREGAR| ");
        System.out.println("2. <<< |LISTAR|  ");
        System.out.println("3. <<< |ELIMINAR| ");
        System.out.println("4. <<< |EDITAR|   ");
        System.out.println("5. <<< |SALIR|");
        System.out.println("Seleccione una opcion [1-5]:");
    }

    public static void inicioCliente() {
        int op;
        do {
            menu();
            op = leer.entero();
            switch (op) {
                case 1 ->
                    cl.leerAgregarCliente();
                case 2 ->
                    cl.leerListaCLiente();
                case 3 ->
                    cl.leerEliminarCliente();
                case 4 ->
                    cl.leerEditarCliente();
                case 5 ->
                    u.volver();

            }
        } while (op != 5);
    }

}
