import java.util.Scanner;

class Ejercicio25 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir cantidad de calificaciones
        System.out.println("Ingrese la cantidad de calificaciones: ");
        int n = texto.nextInt();

        //Definir la operacion
        double suma = 0;

        //Pedir las calificaciones
        for (int i = 1; i <= n; i++) {
            System.out.println("Ingrese la calificacion " + i + ": ");
            double nota = texto.nextDouble();
            suma = suma + nota;
        }

        //Calcular promedio
        double promedio = suma / n;

        System.out.printf("El promedio de las calificaciones es: %.2f", promedio);
    }
}
