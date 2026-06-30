import java.util.Scanner;

public class Menu {

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("===== Gestor de Inventario =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Ver producto");
        System.out.println("3. Actualizar cantidad");
        System.out.println("4. Ver Valor total");
        System.out.println("5. Salir");

    }

    public static int leerOpcion(Scanner sc) {
        return Validador.leerEntero(sc, "Seleccione una opción: ");
    }

}
