import java.util.Scanner;

class Ejercicio40 {

    public static double calcularPromedio(int[] numeros) {
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma = suma + numeros[i];
        }

        return (double) suma / numeros.length;
    }

    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir arreglo
        int[] numeros = new int[5];

        //Pedir datos
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = texto.nextInt();
        }

        //Calcular promedio
        double promedio = calcularPromedio(numeros);

        //Mostrar resultado
        System.out.println("El promedio es: " + promedio);
    }
}
