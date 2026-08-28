import java.util.Scanner; class Ejercicio22 {
     public static void main(String[] args) {
         Scanner text = new Scanner(System.in);
         //Pedir numero entero
         System.out.print("Igrese un numero entero: ");
        int num = text.nextInt();
        //variable tipo long
         long factorial = 1;

         for (int i = 1; i <= num ; i++) {
             factorial = factorial*i;
             System.out.println(+ factorial);

         }
         System.out.println("El valor factorial de " + num + " es " + factorial);
    }
}
