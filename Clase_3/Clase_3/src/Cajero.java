import java.util.Scanner;

public class Cajero {
    public static void main(String[] args) throws Exception {
      Scanner scanner = new Scanner(System.in);
      int opcion;
      do {
        System.out.println("/n Cajero");
        System.out.println("1. Nuevo Pedido");
        System.out.println("2. Cerrar Caja");
        System.out.print("Seleccione una opción: ");
        opcion = scanner.nextInt();

        switch (opcion) {
          case 1:
            System.out.println("Subtotal:");
            double subtotal = scanner.nextDouble();
            double total = calcularTotal(subtotal, 0.10);
            System.out.println("Total con Propina: $" + total);
            break;
          case 2:
            System.out.print("Caja Cerrada: ");
            break;
          default:
            System.out.println("Opción inválida, intente nuevamente");
        }
      } while (opcion != 2);

    }

      static double calcularTotal(double subtotal, double porcentaje) {
        double propina = subtotal * porcentaje;
        return subtotal + propina;

        

    }
}
