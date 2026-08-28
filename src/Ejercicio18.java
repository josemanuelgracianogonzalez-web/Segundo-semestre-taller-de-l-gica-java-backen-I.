import java.util.Scanner; class Ejercicio18 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //Pedir numero
        System.out.print("Ingrese un numero positivo a decontar: ");
        int n = text.nextInt();
        int contador = n;

        while (contador > 0){
            System.out.println(contador);
            contador--;
        }
    }
}
