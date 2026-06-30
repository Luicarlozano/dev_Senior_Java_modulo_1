import java.util.Scanner;

public class Operaciones {

    static String nombreProducto = "";
    static int cantidadProducto = 0;
    static double precioProducto = 0.0;
    static boolean existeProducto = false;

    public static void registrarProducto(Scanner sc) {
        nombreProducto = Validador.leerTexto(sc, "Ingrese el nombre del producto: ");
        cantidadProducto = Validador.leerEntero(sc, "Ingrese la cantidad del producto: ");
        precioProducto = Validador.leerDecimal(sc, "Ingrese el precio Unitario del producto: ");
        existeProducto = true;
        System.out.println("Producto registrado exitosamente.");
    }

    public static void verProducto() {
        if (!existeProducto) {
            System.out.println("No hay producto registrado.");
            return;
        } 
            
        System.out.println("Nombre del producto: " + nombreProducto);
        System.out.println("Cantidad del producto: " + cantidadProducto);
        System.out.println("Precio Unitario del producto: " + precioProducto);
        
    }

    public static void actualizarCantidad(Scanner sc) {
        if (!existeProducto) {
            System.out.println("No hay producto registrado.");
            return;
        }
        cantidadProducto = Validador.leerEntero(sc, "Ingrese la nueva cantidad del producto: ");
        System.out.println("Cantidad actualizada exitosamente.");
    }

    public static void valorTotalInventarioProducto() {
        if (!existeProducto) {
            System.out.println("No hay producto registrado.");
            return;
        }
        double valorTotal = cantidadProducto * precioProducto;
        System.out.println("El valor total del inventario del producto es: " + valorTotal);
    }

    

}
