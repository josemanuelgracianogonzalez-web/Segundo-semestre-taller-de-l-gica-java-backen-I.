import java.util.Scanner; class Ejercicio17 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //pedir el numero entero
        System.out.print("------TABLA DE MULTIPLICAR------ ");
        System.out.print("\nDigite el numero al que quiere grnerarle la tabla: ");
        int numero = text.nextInt();

        for (int i = 1; i <= 10 ; i++) {
            //numero * i = (numero * i)
            System.out.println(numero + "*" + i + "=" + (numero * i));

        }

    }

}
