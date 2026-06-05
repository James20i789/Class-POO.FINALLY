/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.implementación;

import java.util.ArrayList;
import pe.edu.upeu.interfaces.IReserva;
import pe.edu.upeu.modelos.reserva;

/**
 *
 * @JK JAMES RIOS
 */
public class ReservaImpl implements IReserva {

    private static ArrayList<reserva> Holiboli = new ArrayList<>();

    @Override
    // AGREGAR
    public void agregar(reserva r) {
        Holiboli.add(r);
        System.out.println("<< Reserva sucess...");
    }

    @Override
    // LISTAR
    public void listar() {
        if (Holiboli.isEmpty()) {
            System.out.println(" |ERROR| No hay reservas registrados");
        } else {
            int i = 1;
            for (reserva rs : Holiboli) {
                System.out.println(i + ":");
                System.out.println("CLIENTE:" + rs.getCliente().getNombre()
                        + "\nIdReserva:" + rs.getId_reserva()
                        + "\nFECHA:" + rs.getFecha_reserva()
                        + "\nPLATO:" + rs.getNombre_plato()
                        + "\nPRECIO:" + rs.getPrecio());
                i++;
            }
        }
    }

    @Override
    // ELIMINAR
    public void eliminar(int ID) {
        reserva r = buscarPorId(ID);
        if (r != null) {
            Holiboli.remove(r);
            System.out.println(" Reserva ha sido eliminado ");
        } else {
            System.out.println(" |ERROR| No existe una Reserva con el ID");

        }
    }

    @Override
    // EDITAR
    public void editar(int ID, reserva r) {
        reserva rsv = new reserva();
        rsv.setId_reserva(ID);
        rsv.setFecha_reserva(r.getFecha_reserva());
        rsv.setNombre_plato(r.getNombre_plato());
        rsv.setPrecio(r.getPrecio());
        rsv.setCliente(r.getCliente());
        System.out.println(" <<< Reserva Editado con el Id:");
    }

    @Override
    // BÚSQUEDA POR ID - RESERVA
    public reserva buscarPorId(int ID) {
        for (reserva rs : Holiboli) {
            if (rs.getId_reserva() == ID) {
                return rs;
            }
        }
        return null;
    }

}
