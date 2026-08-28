import java.util.Scanner; class Ejercicio13 {
    static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        //Pedir un año
        System.out.println("Digite un año");
        int año = text.nextInt();
        // Identificar si es bisisesto o no
        if ((año % 4 == 0 && año % 100 != 0) || (año % 400 == 0)){
            System.out.println("El año es viciesto");
        }else{
            System.out.println("El año no es viciesto");
        }

    }
}
