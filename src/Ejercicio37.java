import java.util.Scanner;

class Ejercicio37 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir matriz
        int[][] matriz = new int[3][3];

        //Pedir datos
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Ingrese el dato de la fila " + (i + 1) + " columna " + (j + 1) + ": ");
                matriz[i][j] = texto.nextInt();
            }
        }

        //Sumar filas
        for (int i = 0; i < 3; i++) {
            int suma = 0;

            for (int j = 0; j < 3; j++) {
                suma = suma + matriz[i][j];
            }

            System.out.println("La suma de la fila " + (i + 1) + " es: " + suma);
        }

        //Sumar columnas
        for (int j = 0; j < 3; j++) {
            int suma = 0;

            for (int i = 0; i < 3; i++) {
                suma = suma + matriz[i][j];
            }

            System.out.println("La suma de la columna " + (j + 1) + " es: " + suma);
        }
    }
}