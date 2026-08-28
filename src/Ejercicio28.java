import java.util.Scanner;

class Ejercicio28 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir numero
        System.out.println("Ingrese un numero entero positivo: ");
        int numero = texto.nextInt();

        //Definir variables
        int invertido = 0;
        int digito;

        //Invertir numero
        while (numero > 0) {
            digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero = numero / 10;
        }

        //Mostrar resultado
        System.out.println("El numero invertido es: " + invertido);
    }
}
