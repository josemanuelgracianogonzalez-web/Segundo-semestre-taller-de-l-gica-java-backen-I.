import java.util.Scanner; class Ejercico09 {
    public static void main(String[] args) {
        Scanner tex = new Scanner(System.in);
        //Pedir edad
        System.out.println("Ingrese su edad: ");
        int edad = tex.nextInt();
        //Decir si es mayor o menor de edad
        if (edad >= 18 ){
            System.out.println("Es mayor de edad");
        }else{
            System.out.println("Es menor de edad");
        }

    }
}

