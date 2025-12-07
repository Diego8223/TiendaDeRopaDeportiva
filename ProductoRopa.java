public class ProductoRopa {
    private final int codigo;      // Inmutable: asignado solo en el constructor
    private final String nombre;   // Inmutable: asignado solo en el constructor
    private double precio;
    private int cantidad;

    // Constructor
    public ProductoRopa(int codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Getters
    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }

    // Setters
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setPrecio(double precio) { this.precio = precio; }

    // Método para calcular valor total
    public double getValorTotal() {
        return precio * cantidad;
    }

    // Mostrar con formato
    public void mostrar() {
        System.out.printf("%-10d %-30s %,12.2f %10d %,15.2f%n",
                codigo, nombre, precio, cantidad, getValorTotal());
    }
}
