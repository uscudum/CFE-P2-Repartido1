import java.util.Scanner;

public class Ejercicio1 {
    public static void main (String[] args){

        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = leer.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = leer.nextInt();
        double altura = 0.0;

        System.out.println("Bienvenido: " + nombre +
                            " tienes " + edad + " años");

    }

}

//shif + alt + .