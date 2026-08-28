import java.util.Scanner;
public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //Pedir el valor de la compra
        System.out.println("Ingrese el valor de su compra");
        double valCompra = text.nextDouble();
        // Definir la variable descuento
        double descuento;
        //Descuentos
        if (valCompra < 50000) {
            descuento = 0.0;
        } else if (valCompra >= 50000 && valCompra <= 150000) {
            descuento = 0.05;
        } else if (valCompra >=150001 && valCompra<= 300000) {
            descuento = 0.10;
        }else {
            descuento = 0.15;
        }
        double totalPagar = valCompra - (valCompra * descuento);

        System.out.println("Su descuento es de " + (descuento * 100) + "% y su total a pagar es de " + totalPagar);
        }
    }










