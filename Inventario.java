import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/** Control de existencias para una tienda ficticia. */
public class Inventario {
    private static final int STOCK_BAJO = 3;
    private final Map<String, Producto> productos = new LinkedHashMap<>();

    private record Producto(String nombre, int stock) {}

    public static void main(String[] args) {
        new Inventario().ejecutar(new Scanner(System.in), System.out);
    }

    void ejecutar(Scanner entrada, PrintStream salida) {
        salida.println("Inventario de tienda");
        while (true) {
            salida.println("1. Registrar | 2. Reponer | 3. Retirar | 4. Listar | 0. Salir");
            if (!entrada.hasNextLine()) return;
            String opcion = entrada.nextLine().trim();
            try {
                switch (opcion) {
                    case "0" -> { return; }
                    case "1" -> {
                        String codigo = codigo(entrada, salida);
                        if (productos.containsKey(codigo)) {
                            throw new IllegalArgumentException("El código ya existe.");
                        }
                        String nombre = pedir(entrada, salida, "Nombre:");
                        if (nombre.isBlank()) {
                            throw new IllegalArgumentException("Escribe un nombre.");
                        }
                        int stock = cantidad(entrada, salida, true);
                        productos.put(codigo, new Producto(nombre, stock));
                        salida.println("Producto registrado.");
                    }
                    case "2", "3" -> {
                        String codigo = codigo(entrada, salida);
                        Producto producto = productos.get(codigo);
                        if (producto == null) {
                            throw new IllegalArgumentException("Producto no encontrado.");
                        }
                        int unidades = cantidad(entrada, salida, false);
                        boolean entradaStock = opcion.equals("2");
                        if (!entradaStock && unidades > producto.stock()) {
                            throw new IllegalArgumentException("Stock insuficiente.");
                        }
                        int nuevoStock = entradaStock
                                ? Math.addExact(producto.stock(), unidades)
                                : producto.stock() - unidades;
                        productos.put(codigo, new Producto(producto.nombre(), nuevoStock));
                        salida.println("Stock actualizado: " + nuevoStock);
                    }
                    case "4" -> {
                        if (productos.isEmpty()) salida.println("No hay productos.");
                        productos.forEach((codigo, p) -> salida.printf("%s | %s | %d%s%n",
                                codigo, p.nombre(), p.stock(),
                                p.stock() <= STOCK_BAJO ? " | STOCK BAJO" : ""));
                    }
                    default -> salida.println("Opción inválida.");
                }
            } catch (FinEntrada e) {
                return;
            } catch (NumberFormatException | ArithmeticException e) {
                salida.println("La cantidad debe ser un entero dentro del rango permitido.");
            } catch (IllegalArgumentException e) {
                salida.println(e.getMessage());
            }
        }
    }

    private static String pedir(Scanner entrada, PrintStream salida, String mensaje) {
        salida.println(mensaje);
        if (!entrada.hasNextLine()) throw new FinEntrada();
        return entrada.nextLine().trim();
    }

    private static String codigo(Scanner entrada, PrintStream salida) {
        String codigo = pedir(entrada, salida, "Código (letras y números):").toUpperCase(Locale.ROOT);
        if (!codigo.matches("[A-Z0-9]{1,16}")) {
            throw new IllegalArgumentException("Código inválido.");
        }
        return codigo;
    }

    private static int cantidad(Scanner entrada, PrintStream salida, boolean aceptaCero) {
        int cantidad = Integer.parseInt(pedir(entrada, salida, "Cantidad:"));
        if (cantidad < (aceptaCero ? 0 : 1)) {
            throw new IllegalArgumentException("Cantidad inválida.");
        }
        return cantidad;
    }

    private static final class FinEntrada extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
