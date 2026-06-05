package pe.edu.upeu.implementación;

import java.util.ArrayList;
import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.modelos.trabajador;

/**
 *
 * @author LAB 2
 */
public class TrabajadorImpl implements ITrabajador {

    private static ArrayList<trabajador> Holiboli = new ArrayList<>();

    @Override
    // AGREGAR
    public void agregar(trabajador t) {
        Holiboli.add(t);
        System.out.println("<<  |Trabajador registrado|  >>");
    }

    @Override
    // LISTAR
    public void listar() {
        if (Holiboli.isEmpty()) {
            System.out.println("<<< No hay Trabajadores registrados");
        } else {
            int i = 1;
            for (trabajador tr : Holiboli) {
                System.out.println(i + ":");
                tr.mostrarInfo(tr);
                System.out.println(" SALARIO:" + tr.getSalario()
                        + "\nSEGURO:" + tr.getSeguro()
                        + "\nÁREATRABAJO:" + tr.getArea_trabajo()
                        + "\nCARGO:" + tr.getCargo());
                i++;
            }
        }

    }

    @Override
    // ELIMINAR
    public void eliminar(int id) {
        trabajador t = buscarPorId(id);
        if (t != null) {
            Holiboli.remove(t);
            System.out.println("Trabajador con el ID" + id + "ha sido eliminado");
        } else {
            System.out.println("No existe un Trabajador con el ID" + id);

        }
    }

    @Override
    // EDITAR
    public void editar(int ID, trabajador t) {
        trabajador tra = new trabajador();

        tra.setNombre(t.getNombre());
        tra.setApellido(t.getApellido());
        tra.settDocumento(t.gettDocumento());
        tra.setNumero_documento(t.getNumero_documento());
        tra.setSalario(t.getSalario());
        tra.setSeguro(t.getSeguro());
        tra.setArea_trabajo(t.getArea_trabajo());
        tra.setCargo(t.getCargo());
        tra.setIdpersona(ID);
        System.out.println(" <<< |Trabajador Editado con el Id| " + ID);
    }

    @Override
    // BÚSQUEDA POR ID - TRABAJADOR
    public trabajador buscarPorId(int ID) {
        for (trabajador tr : Holiboli) {
            if (tr.getIdpersona() == ID) {
                return tr;
            }
        }
        return null;
    }

}
