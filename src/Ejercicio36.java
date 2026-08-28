import java.util.Scanner;

class Ejercicio36 {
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

        //Mostrar matriz
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
