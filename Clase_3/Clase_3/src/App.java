import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Cuantas personas en la mesa?: ");
        int personas = scanner.nextInt();

        scanner.nextLine(); // Limpiar el buffer del scanner
        
        System.out.print("Nombre del Cliente: ");
        String nombre = scanner.nextLine();
        
        

        System.out.println("La Mesa de " + nombre + " , " + personas + " personas.");


        double subtotal = 120000;
        boolean tienecupon = true;

        boolean aplicaDescuento = subtotal > 100000 && tienecupon;
        System.out.println("Aplica descuento: " + aplicaDescuento);


        
    }
}
