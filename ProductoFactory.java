public class ProductoFactory {
    private ProductoFactory() {}

    public static Producto crearProducto(String nombre, double precio, int cantidad, Categoria categoria) {
        // Aquí podrías ramificar por tipo de producto; simple por ahora
        return new Producto(nombre, precio, cantidad, categoria);
    }
}
