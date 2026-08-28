import java.util.Scanner; class Ejercicio20 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //Ingresar dato inicial
        System.out.println("Ingrese un numero: ");
        int num = text.nextInt();
        //Declarar la operacion antes del ciclo
        int suma = 0;
        //ciclo acumulador
        for (int i = 1; i <= num ; i++) {
            suma = suma + i;
        }
        System.out.println("la suma es: " + suma);
    }
}
