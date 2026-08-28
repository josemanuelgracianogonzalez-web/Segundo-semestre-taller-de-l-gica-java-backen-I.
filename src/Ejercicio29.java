import java.util.Scanner;

class Ejercicio29 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir numero de terminos
        System.out.println("Ingrese la cantidad de terminos: ");
        int n = texto.nextInt();

        //Definir variables
        int anterior = 0;
        int actual = 1;

        //Mostrar serie
        for (int i = 1; i <= n; i++) {
            System.out.println(anterior);

            int siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;
        }
    }
}
