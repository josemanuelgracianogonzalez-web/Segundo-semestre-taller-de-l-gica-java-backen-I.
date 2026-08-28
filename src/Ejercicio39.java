import java.util.Scanner;

class Ejercicio39 {

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Pedir datos
        System.out.println("Ingrese la base del rectangulo: ");
        double base1 = texto.nextDouble();

        System.out.println("Ingrese la altura del rectangulo: ");
        double altura1 = texto.nextDouble();

        System.out.println("Ingrese otra base: ");
        double base2 = texto.nextDouble();

        System.out.println("Ingrese otra altura: ");
        double altura2 = texto.nextDouble();

        //Calcular areas
        double area1 = calcularAreaRectangulo(base1, altura1);
        double area2 = calcularAreaRectangulo(base2, altura2);

        //Mostrar resultados
        System.out.println("El area del primer rectangulo es: " + area1);
        System.out.println("El area del segundo rectangulo es: " + area2);
    }
}
