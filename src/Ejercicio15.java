import java.util.Scanner;

class Ejercicio15 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);

        // Pedir los numeros enteros 1, 2 y 3
        System.out.println("Ingrese el primer numero entero: ");
        int num_1 = text.nextInt();
        System.out.println("Ingrese el segundo numero entero: ");
        int num_2 = text.nextInt();
        System.out.println("Ingrese el tercer numero entero: ");
        int num_3 = text.nextInt();

        // Determinar cual es mayor
        if (num_1 > num_2) {
            if (num_1 > num_3) {
                System.out.println("El numero mayor es el numero " + num_1);
            } else {
                System.out.println("El numero mayor es el numero " + num_3);
            }
        } else {
            if (num_2 > num_3) {
                System.out.println("El numero mayor es el numero " + num_2);
            } else {
                System.out.println("El numero mayor es el numero " + num_3);
            }
        }
    }
}

