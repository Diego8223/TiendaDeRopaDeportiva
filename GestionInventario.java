import java.util.Scanner;

public class GestionInventario {
    private static final int MAX_PRODUCTOS = 50;
    private static final ProductoRopa[] inventario = new ProductoRopa[MAX_PRODUCTOS];
    private static int totalProductos = 0;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcionMenu();
            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> mostrarProductos();
                case 3 -> calcularValorTotalInventario();
                case 4 -> buscarProductoPorCodigo();
                case 5 -> System.out.println(" ¡Gracias por gestionar tu tienda deportiva! Hasta pronto.");
                default -> System.out.println(" Opción no válida. Por favor, elija del 1 al 5.");
            }
        } while (opcion != 5);

        scanner.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("         TIENDA DE ROPA DEPORTIVA – GESTIÓN DE INVENTARIO");
        System.out.println("=".repeat(70));
        System.out.println("1. Registrar nuevo producto");
        System.out.println("2. Mostrar todos los productos");
        System.out.println("3. Calcular valor total del inventario");
        System.out.println("4. Buscar producto por código");
        System.out.println("5. Salir");
        System.out.println("=".repeat(70));
        System.out.print("Elija una opción: ");
    }

    public static int leerOpcionMenu() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void registrarProducto() {
        if (totalProductos >= MAX_PRODUCTOS) {
            System.out.println("No se pueden registrar más productos. Límite alcanzado (máx. 50).");
            return;
        }

        System.out.println("\n--- Registrar nuevo producto deportivo ---");

        int codigo = leerEnteroPositivo("Código del producto: ");
        if (buscarPorCodigo(codigo) != null) {
            System.out.println(" Ya existe un producto con ese código.");
            return;
        }

        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("Nombre no válido.");
            return;
        }

        double precio = leerDecimalPositivo("Precio unitario ($): ");
        int cantidad = leerEnteroPositivo("Cantidad en stock: ");

        inventario[totalProductos] = new ProductoRopa(codigo, nombre, precio, cantidad);
        totalProductos++;
        System.out.println(" Producto registrado exitosamente.");
    }

    public static void mostrarProductos() {
        if (totalProductos == 0) {
            System.out.println("\n Inventario vacío. No hay productos registrados.");
            return;
        }

        System.out.println("\n" + "-".repeat(90));
        System.out.printf("%-10s %-30s %12s %10s %15s%n",
                "CÓDIGO", "NOMBRE", "PRECIO", "STOCK", "VALOR TOTAL");
        System.out.println("-".repeat(90));

        for (int i = 0; i < totalProductos; i++) {
            inventario[i].mostrar();
        }
        System.out.println("-".repeat(90));
    }

    public static void calcularValorTotalInventario() {
        if (totalProductos == 0) {
            System.out.println("\n No hay productos en el inventario.");
            return;
        }

        double total = 0;
        for (int i = 0; i < totalProductos; i++) {
            total += inventario[i].getValorTotal();
        }

        System.out.printf("\n VALOR TOTAL DEL INVENTARIO: $%,.2f%n", total);
    }

    public static void buscarProductoPorCodigo() {
        if (totalProductos == 0) {
            System.out.println("\n Inventario vacío.");
            return;
        }

        int codigo = leerEnteroPositivo("Ingrese el código del producto a buscar: ");
        ProductoRopa prod = buscarPorCodigo(codigo);

        if (prod != null) {
            System.out.println("\n Producto encontrado:");
            System.out.println("-".repeat(90));
            System.out.printf("%-10s %-30s %12s %10s %15s%n",
                    "CÓDIGO", "NOMBRE", "PRECIO", "STOCK", "VALOR TOTAL");
            System.out.println("-".repeat(90));
            prod.mostrar();
            System.out.println("-".repeat(90));
        } else {
            System.out.println("  Producto no encontrado.");
        }
    }

    public static ProductoRopa buscarPorCodigo(int codigo) {
        for (int i = 0; i < totalProductos; i++) {
            if (inventario[i].getCodigo() == codigo) {
                return inventario[i];
            }
        }
        return null;
    }

    public static int leerEnteroPositivo(String mensaje) {
        int valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor > 0) return valor;
                System.out.println("❌ El número debe ser positivo.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    public static double leerDecimalPositivo(String mensaje) {
        double valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = Double.parseDouble(scanner.nextLine().trim());
                if (valor > 0) return valor;
                System.out.println(" El valor debe ser positivo.");
            } catch (NumberFormatException e) {
                System.out.println(" Entrada inválida. Ingrese un número decimal.");
            }
        }
    }
}
//GestionInventario.java