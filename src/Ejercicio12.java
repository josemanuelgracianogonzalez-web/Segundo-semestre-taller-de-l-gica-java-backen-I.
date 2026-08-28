import java.util.Scanner; class Ejercicio12 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //Pedir el peso y estatura
        System.out.println("Ingrese su peso en kg: ");
        double peso = text.nextDouble();
        System.out.println("Ingrese su estatura en m: ");
        double estatura = text.nextDouble();
        // Calcula IMC
        double imc = peso / Math.pow(estatura, 2);
        //Mostrar IMC
        System.out.printf("Su IMC es de: %.2f" , imc);

        if (imc < 18.5) {
            System.out.println("Pese bajo ");
        } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Peso normal ");
        } else if (imc >= 25 && imc <= 29.9) {
            System.out.println("Esta en sobrepeso ");
        } else {
            System.out.println("Tiene obesidad ");
        }
    }
}