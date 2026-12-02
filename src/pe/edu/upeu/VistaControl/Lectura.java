package pe.edu.upeu.VistaControl;

import java.io.Console;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

final class Lectura {
    private final Scanner entrada;

    Lectura() {
        Console consola = System.console();
        entrada = new Scanner(System.in, consola == null ? StandardCharsets.UTF_8 : consola.charset());
    }

    private String linea(String mensaje) {
        System.out.print(mensaje + ": ");
        System.out.flush();
        if (!entrada.hasNextLine()) {
            throw new FinDeEntrada();
        }
        return entrada.nextLine().strip();
    }

    String texto(String mensaje) {
        while (true) {
            String valor = linea(mensaje);
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Este campo es obligatorio.");
        }
    }

    int id(String mensaje) {
        return entero(mensaje, Integer.MAX_VALUE, "Ingresa un ID entero positivo.");
    }

    int opcion(int maximo) {
        return entero("Selecciona una opción", maximo, "Elige una opción entre 1 y " + maximo + ".");
    }

    private int entero(String mensaje, int maximo, String error) {
        while (true) {
            try {
                int valor = Integer.parseInt(linea(mensaje));
                if (valor >= 1 && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException ignorada) {
                // Volver a pedir el dato cuando no sea un entero válido.
            }
            System.out.println(error);
        }
    }

    BigDecimal importe(String mensaje) {
        while (true) {
            String valor = linea(mensaje);
            if (valor.matches("[0-9]+([.,][0-9]{1,2})?")) {
                return new BigDecimal(valor.replace(',', '.'));
            }
            System.out.println("Ingresa un importe no negativo con hasta dos decimales.");
        }
    }

    LocalDate fecha() {
        while (true) {
            String valor = linea("Fecha (AAAA-MM-DD)");
            if (valor.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
                try {
                    LocalDate fecha = LocalDate.parse(valor);
                    if (fecha.getYear() > 0) {
                        return fecha;
                    }
                } catch (DateTimeParseException ignorada) {
                    // Volver a pedir el dato cuando la fecha no exista en el calendario.
                }
            }
            System.out.println("Ingresa una fecha válida en formato AAAA-MM-DD.");
        }
    }

    static final class FinDeEntrada extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
