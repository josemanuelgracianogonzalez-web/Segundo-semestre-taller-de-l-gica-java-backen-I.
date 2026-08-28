import java.util.Scanner;
public class Ejercicio06 {
   public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);
        //Pedir el monto a cambiar
        System.out.println("Ingrese el monto a cambiar en COP: ");
        double monto = texto.nextDouble();
//Operacion de cambio
        final double tasa = 3.118;
        double cambio =  monto/tasa ;
// Imprimir resultados
        System.out.printf("Su dinero en USD es: %.2f" , cambio);

    }
}