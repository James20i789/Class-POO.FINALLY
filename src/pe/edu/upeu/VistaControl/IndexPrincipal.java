/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.VistaControl;

import pe.edu.pe.utils.Lectura;
import pe.edu.pe.utils.Utilitarios;

/**
 *
 * @JK JAMES RIOS
 */
public class IndexPrincipal {

    static Lectura leer = new Lectura();
    static clienteIndex cl = new clienteIndex();
    static trabajadorINDEX tr = new trabajadorINDEX();
    static Utilitarios u = new Utilitarios();
    
    // MENÚ.CRUD - PRINCIPAL DESIGNER
    public static void menu() {
        System.out.println("\n=========  |MENU PRINCIPAL|  =========");
        System.out.println("1. <<< |CLIENTES| ");
        System.out.println("2. <<< |TRABAJADOR| ");
        System.out.println("3. <<< |SALIR|  ");
        System.out.println("Seleccione una opcion [1-3]:");
    }

    public static void inicio() {
        int op;
        do {
            menu();
            op = leer.entero();
            switch (op) {
                case 1 ->
                    cl.inicioCliente();
                case 2 ->
                    tr.inicioTrabajador();
                case 3 ->
                    u.salir();

            }
        } while (op != 3);
    }

}
