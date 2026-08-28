import java.util.Scanner; class Ejercicio11 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);
        //Pedir el numero entero
        System.out.println("Digite un numero entero: ");
        int numero = texto.nextInt();
        //clasificar
        if (numero < 0) {
            System.out.println("El numero es negativo");
        } else {
            if (numero == 0) {
                System.out.println("El numero es cero");
            } else {
                if (numero % 2 == 0) {
                    System.out.println("El numero es positivo par");
                } else {
                    System.out.println("El numero es positivo e impar");
                }
            }
        }
    }
}

