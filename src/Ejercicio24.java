import java.util.Scanner; class Ejercicio24 {
    public static void main(String[] args) {
        Scanner texto = new Scanner(System.in);
        //Pedir N
        System.out.println("Ingrese un numero");
        int n = texto.nextInt();
       //Definir la operacion
        int suma = 0;

        for (int i = 1; i <= n ; i++) {
            if (i % 2 == 0){
                suma +=i;
            }
        }
        System.out.println("Ls suma de los numeros pares es: " + suma);

    }
}
