import java.util.Scanner;
public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //Pedir notas 1,2 y 3
        System.out.println("Ingrse su primera nota: ");
        double nota1 = teclado.nextDouble();
        System.out.println("Ingrese su segunda nota: ");
        double nota2 = teclado.nextDouble();
        System.out.println("Ingrese su tercera nota: ");
        double nota3 = teclado.nextDouble();

        double promedio = (nota1 + nota2 + nota3)/3.0;

        System.out.printf("Su promedio es : %.2f" , promedio);

    }
}
