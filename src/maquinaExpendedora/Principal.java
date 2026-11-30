package maquinaExpendedora;

import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);
    Maquina expendedora1;

    public Principal() {
        Maquina expendedora1 = new Maquina();
        run();
    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();

    }

    public void run() {
        System.out.println("");
        tragarMoneda();
    }

    public void tragarMoneda() {

        do {
            System.out.println("Introduzca una moneda de 10, 20 o 50 céntimos: ");
            System.out.println("Cantidad actual: " + expendedora1.getMonedero());
            if (sc.hasNextInt()) {
                expendedora1.setMonedero(expendedora1.getMonedero() + sc.nextInt());

            } else {
                System.out.println("Error en el tipo de dato.");
                sc.next();
            }
        } while (expendedora1.getMonedero() < Maquina.getPRECIO_PRODUCTO());

    }
}
