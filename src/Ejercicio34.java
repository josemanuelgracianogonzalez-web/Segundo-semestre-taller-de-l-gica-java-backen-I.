import java.util.Scanner;

class Ejercicio34 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir arreglo
        int[] numeros = new int[10];

        //Definir contador
        int contador = 0;

        //Pedir datos
        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = texto.nextInt();

            if (numeros[i] % 2 == 0) {
                contador++;
            }
        }

        //Mostrar resultado
        System.out.println("La cantidad de numeros pares es: " + contador);
    }
}
