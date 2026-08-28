import java.util.Scanner; class Ejercicio23 {
    public static void main(String[] args) {
        Scanner tex = new Scanner(System.in);

        System.out.println("1. sumar");
        System.out.println("2. Restar");
        System.out.println("3. Salir");

        System.out.println("Por favor ingrese una opcion");
        int opcicion = tex.nextInt();


        while (opcicion != 3) {

            if (opcicion == 1){
                System.out.println("1. sumar");
                System.out.println("2. Restar");
                System.out.println("3. Salir");
            } else if (opcicion == 2) {
                System.out.println("1. sumar");
                System.out.println("2. Restar");
                System.out.println("3. Salir");
            }else{
                System.out.println("Opcion invalida");
            }
            System.out.println("Ingrese otra opcion");
            opcicion = tex.nextInt();
        }
        System.out.println("saliste con exito");
        }

    }

