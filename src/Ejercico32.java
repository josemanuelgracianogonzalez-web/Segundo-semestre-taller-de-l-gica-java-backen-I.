import java.util.Scanner;

class Ejercicio32 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir arreglo
        int[] numeros = new int[10];

        //Definir suma
        int suma = 0;

        //Pedir datos
        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = texto.nextInt();
            suma = suma + numeros[i];
        }

        //Calcular promedio
        double promedio = suma / 10.0;

        //Mostrar resultados
        System.out.println("La suma es: " + suma);
        System.out.println("El promedio es: " + promedio);
    }
}
