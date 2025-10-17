package clases;


import java.util.InputMismatchException;
import java.util.Scanner;

public class InputMissmatch {
    public int InputMissmatch(String mensaje)  {
            Scanner sc = new Scanner(System.in);
            boolean flag = true;
            int numero = -1;
            while (flag) {
                try {
                    System.out.println(mensaje);
                    numero = sc.nextInt();
                    flag = false;
                } catch (InputMismatchException e) {
                    System.out.println("Eso no es un number!!!");
                    sc.nextLine();

                }
            } return numero;

        }
    }
