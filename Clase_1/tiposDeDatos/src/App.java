import java.util.Scanner;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {

        //Tipos de datos primitivos - declaración de variables
        int edad;
        double salario;
        float promedio;
        char sexo;
        boolean estado;
        String nombre;

        // //entrada de datos por consola 
        // Scanner entrada = new Scanner(System.in);

        // System.out.println("Digite el Nombre del estudiante: ");
        // nombre = entrada.nextLine(); 
        // System.out.println("Digite la edad: ");
        // edad = entrada.nextInt();
        // System.out.println("Digite el salario: ");
        // salario = entrada.nextDouble();
        // System.out.println("Digite el sexo: ");
        // sexo = entrada.next().charAt(0);
        // System.out.println("Digite el estado: ");
        // estado = entrada.nextBoolean();
        // System.out.println("Digite el promedio: ");
        // promedio = entrada.nextFloat();


        // //salida de datos por consola
        // System.out.println("El Nombre del estudiante es: " + nombre);

        //entrada de datos por ventana emergente
        nombre = JOptionPane.showInputDialog("Digite el Nombre del estudiante: ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Digite la edad del estudiante: "));
        salario = Double.parseDouble(JOptionPane.showInputDialog("Digite el salario del estudiante: "));
        promedio = Float.parseFloat(JOptionPane.showInputDialog("Digite el promedio del estudiante: "));
        sexo = JOptionPane.showInputDialog("Digite el sexo del estudiante: ").charAt(0);
        estado = Boolean.parseBoolean(JOptionPane.showInputDialog("Digite el estado del estudiante: "));

        //salida de datos por ventana emergente
        JOptionPane.showMessageDialog(null, "El Nombre del estudiante es: " + nombre);
        JOptionPane.showMessageDialog(null, "La edad del estudiante es: " + edad);
        JOptionPane.showMessageDialog(null, "El salario del estudiante es: " + salario);
        JOptionPane.showMessageDialog(null, "El promedio del estudiante es: " + promedio);
        JOptionPane.showMessageDialog(null, "El sexo del estudiante es: " + sexo);
        JOptionPane.showMessageDialog(null, "El estado del estudiante es: " + estado);


       
    }
}
