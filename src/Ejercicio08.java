 import java.util.Scanner; class Ejercicio08 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);
        //Pedir numero
        System.out.println("Ingrrese un numero cualquiera: ");
         double numero = texto.nextDouble();
        //Decir si es positivo, negativo o 0

        if (numero == 0){
            System.out.println("El numero es 0");
        } else if (numero > 0) {
            System.out.println("El numero es positivo");
        } else {
            System.out.println("El numero es negativo");
        }

    }
}
