import java.util.Scanner;
class Ejercicio02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        //Pedir datos
        System.out.println("Ingrese la base de el rectangulo: ");
        double base = teclado.nextDouble();

        System.out.println("Ingrese la altura del rectangulo: ");
        double altura = teclado.nextDouble();

        double area = base * altura;
        double perimetro = 2 * (base + altura);

        //Mostrar resultados

        System.out.println("El area del rectangulo es: " + area + "\nEl perimetro de el rectangulo es: " + perimetro);

    }
}
