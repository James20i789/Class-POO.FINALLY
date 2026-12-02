package pe.edu.upeu;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

public final class PruebasConsola {
    public static void main(String[] args) throws IOException, InterruptedException {
        Path jar = Path.of(args[0]);
        clientesYReservas(jar);
        trabajadores(jar);
        String entradaCortada = ejecutar(jar, "1\n1\n6\n");
        esperarEnOrden(entradaCortada, "Nombre:", "Fin de la entrada.", "Saliendo del sistema...");
        String nuevaSesion = ejecutar(jar, "1\n2\n5\n4\n");
        esperarEnOrden(nuevaSesion, "No hay registros.", "Saliendo del sistema...");
        System.out.println("Pruebas del JAR correctas.");
    }

    private static void clientesYReservas(Path jar) throws IOException, InterruptedException {
        String salida = ejecutar(jar, """
                hola
                9
                1
                1
                -5
                7

                María
                Ríos
                DNI
                00123456
                Correo
                Frecuente
                1
                7
                6
                7
                5
                3
                1
                10
                999
                2
                1
                10
                7
                2027-02-29
                2028-02-29
                Ají de gallina
                12,345
                12,50
                4
                10
                999
                6
                10
                4
                10
                7
                2028-03-01
                Causa limeña
                15
                5
                1
                4
                7
                María Lucía
                Ríos
                DNI
                00123456
                Teléfono
                Frecuente
                3
                7
                5
                3
                2
                3
                10
                6
                10
                5
                1
                3
                7
                2
                5
                4
                """);
        esperarEnOrden(salida,
                "Elige una opción entre 1 y 4.", "Elige una opción entre 1 y 4.",
                "Ingresa un ID entero positivo.", "Este campo es obligatorio.", "Registro agregado (ID 7).",
                "Ya existe un registro con ID 7.", "Nombre: María Ríos", "Documento: DNI 00123456",
                "No existe un cliente con ID 999.", "No hay registros.", "Ingresa una fecha válida",
                "Ingresa un importe no negativo", "Registro agregado (ID 10).",
                "No existe un cliente con ID 999.", "Cliente: María Ríos (ID 7)", "Fecha: 2028-02-29",
                "Plato: Ají de gallina", "Precio: 12.50", "Registro actualizado (ID 10).",
                "Registro actualizado (ID 7).", "tiene reservas asociadas",
                "Cliente: María Lucía Ríos (ID 7)", "Fecha: 2028-03-01", "Plato: Causa limeña",
                "Precio: 15.00", "Registro eliminado (ID 10).", "No existe un registro con ID 10.",
                "Registro eliminado (ID 7).", "No hay registros.", "Saliendo del sistema...");
    }

    private static void trabajadores(Path jar) throws IOException, InterruptedException {
        String salida = ejecutar(jar, """
                2
                1
                2
                Luis
                Díaz
                DNI
                00000017
                NaN
                -12
                1000.25
                Sí
                Cocina
                Encargado
                2
                4
                99
                4
                2
                Luis
                Díaz
                DNI
                00000017
                1500,5
                Sí
                Atención
                Jefe
                6
                2
                3
                2
                2
                5
                4
                """);
        esperarEnOrden(salida,
                "Ingresa un importe no negativo", "Ingresa un importe no negativo",
                "Registro agregado (ID 2).", "Salario: 1000.25", "Área de trabajo: Cocina",
                "No existe un registro con ID 99.", "Registro actualizado (ID 2).",
                "Salario: 1500.50", "Área de trabajo: Atención", "Cargo: Jefe",
                "Registro eliminado (ID 2).", "No hay registros.", "Saliendo del sistema...");
    }

    private static String ejecutar(Path jar, String comandos) throws IOException, InterruptedException {
        Path entrada = Files.createTempFile("class-poo-entrada-", ".txt");
        Path salida = Files.createTempFile("class-poo-salida-", ".txt");
        try {
            Files.writeString(entrada, comandos, StandardCharsets.UTF_8);
            String java = ProcessHandle.current().info().command().orElseThrow();
            Process proceso = new ProcessBuilder(java, "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8",
                    "-jar", jar.toString())
                    .redirectInput(entrada.toFile())
                    .redirectErrorStream(true)
                    .redirectOutput(salida.toFile())
                    .start();
            if (!proceso.waitFor(15, TimeUnit.SECONDS)) {
                proceso.destroyForcibly().waitFor(5, TimeUnit.SECONDS);
                throw new AssertionError("La consola no terminó dentro de 15 segundos");
            }
            String texto = Files.readString(salida, StandardCharsets.UTF_8);
            if (proceso.exitValue() != 0 || texto.contains("Exception in thread")) {
                throw new AssertionError("El JAR terminó con errores:\n" + texto);
            }
            return texto;
        } finally {
            Files.deleteIfExists(entrada);
            Files.deleteIfExists(salida);
        }
    }

    private static void esperarEnOrden(String salida, String... mensajes) {
        int posicion = 0;
        for (String mensaje : mensajes) {
            int siguiente = salida.indexOf(mensaje, posicion);
            if (siguiente < 0) {
                throw new AssertionError("Falta el mensaje «" + mensaje + "» en la posición esperada.\n" + salida);
            }
            posicion = siguiente + mensaje.length();
        }
    }
}
