import java.util.Scanner;

class Ejercicio27 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir numero
        System.out.println("Ingrese un numero entero mayor que 1: ");
        int numero = texto.nextInt();

        //Definir variable
        boolean primo = true;

        //Comprobar si es primo
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                primo = false;
            }
        }

        //Mostrar resultado
        if (primo) {
            System.out.println("El numero es primo");
        } else {
            System.out.println("El numero no es primo");
        }
    }
}
