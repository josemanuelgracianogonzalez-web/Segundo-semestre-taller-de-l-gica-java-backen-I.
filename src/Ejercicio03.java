import java.util.Scanner;
class Ejercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        // Pedir datos de temperatura
        System.out.println("Ingrese la temperatura en grados celcius:  ");
        double celcius = teclado.nextDouble();
        //Operacion
        double fahrenheit = (celcius * 9.0/5.0) + 32;
        //Mostrar datos
        System.out.println(String.format("La temperatura em Fahremheid es de: %.2f" , fahrenheit));

    }
}
