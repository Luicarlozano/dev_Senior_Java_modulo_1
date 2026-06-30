public class Condicionales {
    public static void main(String[] args) throws Exception {
       double cuenta = 150000;

       if (cuenta > 200000) {
        System.out.println("Descuento Vip (15%)");
       } else if (cuenta > 100000) {
        System.out.println("Descuento Normal (10%)");
       } else {
        System.out.println("No Aplica descuento");
       }
    }
}
