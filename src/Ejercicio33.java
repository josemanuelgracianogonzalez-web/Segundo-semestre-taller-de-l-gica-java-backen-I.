import java.util.Scanner;

class Ejercicio33 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir arreglo
        int[] numeros = new int[8];

        //Pedir datos
        for (int i = 0; i < 8; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = texto.nextInt();
        }

        //Definir maximo y minimo
        int maximo = numeros[0];
        int minimo = numeros[0];

        //Comparar numeros
        for (int i = 1; i < 8; i++) {
            if (numeros[i] > maximo) {
                maximo = numeros[i];
            }

            if (numeros[i] < minimo) {
                minimo = numeros[i];
            }
        }

        //Mostrar resultados
        System.out.println("El numero maximo es: " + maximo);
        System.out.println("El numero minimo es: " + minimo);
    }
}