import java.util.Scanner; class Ejercicio19 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //Definir la variable
        int numero;

        do {
            System.out.println("Ingrese un numero positivo por favor: ");
            numero = text.nextInt();
        } while (numero <= 0);
        System.out.println("Gracias ingresaste el dato correspondiente: " + numero);

    }
}
