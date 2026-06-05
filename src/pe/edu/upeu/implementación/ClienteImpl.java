/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.implementación;

import java.util.ArrayList;
import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.modelos.cliente;

/**
 *
 * @JK JAMES RIOS
 */
public class ClienteImpl implements ICliente {

    private static ArrayList<cliente> Holiboli = new ArrayList<>();

    @Override
    // AGREGAR
    public void agregar(cliente c) {
        Holiboli.add(c);
        System.out.println("<< |Cliente registrado| >>");

    }

    @Override
    // LISTAR
    public void listar() {
        if (Holiboli.isEmpty()) {
            System.out.println(" --- |No hay clientes registrados| --- ");
        } else {
            int i = 1;
            for (cliente cl : Holiboli) {
                System.out.println(i + ":");
                cl.mostrarInfo(cl);
                System.out.println(" <<< INFO CONTACTO:" + cl.getInfocontacto()
                        + "\nTIPO CLIENTE:" + cl.getTipocliente());
                i++;
            }
        }
    }

    @Override
    // ELIMINAR
    public void eliminar(int ID) {
        cliente c = buscarPorId(ID);
        if (c != null) {
            Holiboli.remove(c);
            System.out.println(" CLIENTE CON EL ID " + ID + "ha sido eliminado");
        } else {
            System.out.println(" |ERROR| No existe un cliente con el ID" + ID);

        }
    }

    @Override
    // EDITAR
    public void editar(int ID, cliente c) {
        cliente clt = new cliente();

        clt.setNombre(c.getNombre());
        clt.setApellido(c.getApellido());
        clt.settDocumento(c.gettDocumento());
        clt.setNumero_documento(c.getNumero_documento());
        clt.setInfocontacto(c.getInfocontacto());
        clt.setTipocliente(c.getTipocliente());
        clt.setIdpersona(ID);
        System.out.println(" |CLIENTE EDITADO CON EL ID| " + ID);

    }

    @Override
    // BÚSQUEDA POR ID - CLIENTE
    public cliente buscarPorId(int ID) {
        for (cliente cl : Holiboli) {
            if (cl.getIdpersona() == ID) {
                return cl;
            }
        }
        return null;
    }

}
