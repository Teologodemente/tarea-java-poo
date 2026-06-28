/**
 * Clase que representa un producto en el sistema de inventario.
 * Aquí aplicamos la creación de la clase y la definición de sus atributos.
 */
class Producto {
    // 1. ATRIBUTOS (Características del objeto)
    private String nombre;
    private double precio;
    private int cantidadStock;

    /**
     * 2. CONSTRUCTOR
     * Es el encargado de inicializar los atributos cuando creamos un nuevo objeto.
     */
    public Producto(String nombre, double precio, int cantidadStock) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    /**
     * 3. MÉTODOS (Acciones que el objeto puede realizar)
     * Este método imprime en la pantalla toda la información del producto.
     */
    public void mostrarInformacion() {
        System.out.println("Producto: " + nombre + " | Precio: $" + precio + " | Stock disponible: " + cantidadStock);
    }

    /**
     * Este método simula una venta y resta las unidades del inventario.
     * Incluye una validación lógica para evitar vender más de lo que existe.
     */
    public void vender(int cantidad) {
        if (cantidad <= cantidadStock) {
            cantidadStock -= cantidad; // Resta la cantidad al stock
            System.out.println("-> Venta Exitosa: Se han vendido " + cantidad + " unidades de " + nombre);
        } else {
            System.out.println("-> ERROR: Stock insuficiente para vender " + cantidad + " unidades de " + nombre);
        }
    }
}

/**
 * CLASE PRINCIPAL (Main)
 * Es el punto de partida donde corre nuestra aplicación.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE PRODUCTOS ===");

        // 4. INSTANCIACIÓN DE OBJETOS
        // Usamos el molde 'Producto' y el comando 'new' para crear dos artículos reales en memoria.
        Producto prod1 = new Producto("Laptop Mac", 1200.00, 8);
        Producto prod2 = new Producto("Audífonos Inalámbricos", 89.99, 4);

        // 5. PRUEBA DE LOS MÉTODOS
        // Mostramos el estado inicial de los productos
        System.out.println("\n[Inventario Inicial]");
        prod1.mostrarInformacion();
        prod2.mostrarInformacion();

        // Simulamos el proceso de ventas
        System.out.println("\n[Procesando Ventas en Línea]");
        prod1.vender(3);  // Compra válida (debe restar del stock)
        prod2.vender(10); // Compra inválida (debe mandar el mensaje de error por stock insuficiente)

        // Mostramos el inventario actualizado para validar los cambios
        System.out.println("\n[Inventario Actualizado]");
        prod1.mostrarInformacion();
        prod2.mostrarInformacion();
    }
}
