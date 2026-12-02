package pe.edu.upeu.modelos;

import java.math.BigDecimal;
import java.math.RoundingMode;

final class Validacion {
    private Validacion() {
    }

    static int id(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        return id;
    }

    static String texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
        return valor.strip();
    }

    static BigDecimal importe(BigDecimal valor, String campo) {
        if (valor == null || valor.signum() < 0 || valor.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(
                    "El " + campo + " debe ser un importe no negativo con hasta dos decimales.");
        }
        return valor.setScale(2, RoundingMode.UNNECESSARY);
    }
}
