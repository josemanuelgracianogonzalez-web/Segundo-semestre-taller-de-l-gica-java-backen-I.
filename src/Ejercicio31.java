import java.util.Scanner;

class Ejercicio31 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir arreglo
        int[] numeros = new int[5];

        //Pedir datos
        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = texto.nextInt();
        }

        //Mostrar arreglo
        for (int i = 0; i < 5; i++) {
            System.out.println("Numero " + (i + 1) + ": " + numeros[i]);
        }
    }
}