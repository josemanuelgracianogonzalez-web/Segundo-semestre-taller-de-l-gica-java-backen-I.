    import java.util.Scanner; public class Ejercicio07 {
        public static void main(String[] args) {
            Scanner texto = new Scanner(System.in);
            //Pedir numero
            System.out.println("Ingrese un numero entero porfavor: ");
            int numero = texto.nextInt();
            //Indicar si es par o impar
            if (numero % 2 == 0){
                System.out.println("El numero es par");
            } else {
                System.out.println("El numero es impar");
            }
        }
    }
