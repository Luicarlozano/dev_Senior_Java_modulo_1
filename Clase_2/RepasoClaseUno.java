package Clase_2;

import java.util.Scanner;

public class RepasoClaseUno{
    public static void main (String[] args) {
        String nombre;
        int edad;
        double estatura;

        nombre = "Juan";
        edad = 25;
        estatura = 1.75;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite el nombre del estudiante: ");
        nombre = entrada.nextLine();
        System.out.println("Digite la edad del estudiante: ");
        edad = entrada.nextInt();
        System.out.println("Digite la estatura del estudiante: ");
        estatura = entrada.nextDouble();

        System.out.println("El nombre del estudiante es: " + nombre);
        System.out.println("La edad del estudiante es: " + edad);
        System.out.println("La estatura del estudiante es: " + estatura);

    }
}