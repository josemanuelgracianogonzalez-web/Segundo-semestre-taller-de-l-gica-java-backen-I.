import java.util.Scanner;

class Ejercicio38 {

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir numeros
        System.out.println("Ingrese el primer numero: ");
        int numero1 = texto.nextInt();

        System.out.println("Ingrese el segundo numero: ");
        int numero2 = texto.nextInt();

        System.out.println("Ingrese el tercer numero: ");
        int numero3 = texto.nextInt();

        //Mostrar resultados
        System.out.println("El primer numero es par: " + esPar(numero1));
        System.out.println("El segundo numero es par: " + esPar(numero2));
        System.out.println("El tercer numero es par: " + esPar(numero3));
    }
}
