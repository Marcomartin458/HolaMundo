package clases;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Calculadora {

    public Calculadora() {
    }

    public void PedirNumero() {
        boolean hola = true;
        do {
            System.out.println("1. Sumar  2. Restar 3. Multiplicar  0. Salir");
            int num1 = comprobar();

            switch (num1) {
                case 1:
                    System.out.println("La suma es: " + suma());
                    break;
                case 2:
                    System.out.println("La resta es: " + resta());
                    break;
                case 3:
                    System.out.println("La multiplicación es: " + multi());
                    break;
                case 0:
                    System.out.println("Hasta la próxima!");
                    hola = false;
                    break;
                default:
                    System.out.println("Esa no es una opción, prueba de nuevo");
                    break;
            }

        } while (hola);
    }

    private int comprobar() {
        Scanner sc = new Scanner(System.in);

        boolean flag = true;
        int numero = -1;
        while (flag) {
            try {
                System.out.println();
                numero = sc.nextInt();
                flag = false;
            } catch (InputMismatchException e) {
                System.out.println("Eso no es un number!!!");
                sc.nextLine();
                PedirNumero();
            }
        }
        return numero;
    }

    private int suma() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        int num2 = sc.nextInt();
        System.out.println("Introduce otro número: ");
        int num3 = sc.nextInt();
        return num2 + num3;
    }

    private int resta() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        int num2 = sc.nextInt();
        System.out.println("Introduce otro número: ");
        int num3 = sc.nextInt();
        return num2 - num3;
    }

    private int multi() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        int num2 = sc.nextInt();
        System.out.println("Introduce otro número: ");
        int num3 = sc.nextInt();
        return num2 * num3;
    }
}
