import java.util.Scanner;

class Ejercicio30 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir cantidad de estudiantes
        System.out.println("Ingrese la cantidad de estudiantes: ");
        int n = texto.nextInt();

        //Definir variables
        double suma = 0;
        int aprobados = 0;
        int reprobados = 0;

        //Pedir calificaciones
        for (int i = 1; i <= n; i++) {
            System.out.println("Ingrese la nota del estudiante " + i + ": ");
            double nota = texto.nextDouble();

            suma = suma + nota;

            if (nota >= 3.0) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        //Calcular promedio
        double promedio = suma / n;

        //Mostrar resultados
        System.out.printf("El promedio del curso es: %.2f%n", promedio);
        System.out.println("Total de aprobados: " + aprobados);
        System.out.println("Total de reprobados: " + reprobados);
    }
}
