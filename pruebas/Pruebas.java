import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Pruebas {
    public static void main(String[] args) throws IOException {
        String movimientos = capturar((out) -> new Inventario().ejecutar(new Scanner(
                "1\nCU01\nCuaderno\n5\n1\ncu01\n3\nCU01\n6\n3\nCU01\n2\n4\n2\ncu01\n2\n4\n0\n"), out));
        contiene(movimientos, "El código ya existe.");
        contiene(movimientos, "Stock insuficiente.");
        contiene(movimientos, "CU01 | Cuaderno | 3 | STOCK BAJO");
        contiene(movimientos, "CU01 | Cuaderno | 5");
        contiene(capturar(out -> new Inventario().ejecutar(new Scanner("4\n"), out)), "No hay productos.");

        System.out.println("OK: pruebas de Inventario.");
    }

    private interface Consola { void ejecutar(PrintStream salida) throws IOException; }

    private static String capturar(Consola consola) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream salida = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            consola.ejecutar(salida);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private static void contiene(String actual, String esperado) {
        if (!actual.contains(esperado)) {
            throw new AssertionError("Se esperaba: " + esperado + "\nSe obtuvo: " + actual);
        }
    }
}
