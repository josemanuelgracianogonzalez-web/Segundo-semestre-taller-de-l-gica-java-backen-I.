import java.util.Scanner;

class Ejercicio35 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir arreglo
        int[] numeros = new int[6];

        //Pedir datos
        for (int i = 0; i < 6; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = texto.nextInt();
        }

        //Mostrar arreglo invertido
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }
}
