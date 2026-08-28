import java.util.Scanner; public class Ejercicio10 {
    static void main(String[] args) {
        Scanner texto = new Scanner(System.in);
        //Pedir los datos
        System.out.println("Ingrese su nota final");
        double notaFin = texto.nextDouble();
        //Decir si se aprobo o no
        if (notaFin >= 3.0){
            System.out.println("Aprovaste felicidades 😁😁😁");
        } else {
            System.out.println("Reprobo por vago 😤😤😤");
        }

    }
}
