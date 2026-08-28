import java.util.Scanner;
class Ejercicio04 {
    public void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
//Pedir radio
        System.out.println("Digite el radio del circulo: ");
        double radio = teclado.nextDouble();
//Calculos de area y circunferencia
        double area = Math.PI * Math.pow(radio,2);
        double circunferencia = 2 * Math.PI * radio;

        System.out.printf("El are del circulo es %.2f y su circunferencia es %.2f" , area, circunferencia );



    }
}
