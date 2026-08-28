import java.util.Scanner;

class Ejercicio26 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);

        //Definir la clave
        final int claveCorrecta = 1234;
        int clave;
        int intentos = 0;

        //Pedir clave
        do {
            System.out.println("Ingrese su clave: ");
            clave = texto.nextInt();
            intentos++;

            if (clave == claveCorrecta) {
                System.out.println("Acceso concedido");
            } else {
                System.out.println("Clave incorrecta");
            }

        } while (clave != claveCorrecta && intentos < 3);

        //Mostrar resultado
        if (clave != claveCorrecta) {
            System.out.println("Cuenta bloqueada");
        }
    }
}
