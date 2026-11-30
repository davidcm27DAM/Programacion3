package maquinaExpendedora;

import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);
    Maquina expendedora1;

    public Principal() {
        expendedora1 = new Maquina("pañuelo", 50);
        run();
    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();

    }

    public void run() {
        boolean operar = true;
        while (operar) {
            if (expendedora1.getStock() > 0) {
                System.out.println("Introduzca monedas hasta alcanzar " + expendedora1.getPRECIO_PRODUCTO() +
                        " céntimos para comprar " + expendedora1.getProducto());

                tragarMoneda();
                vender();
                devolverMonedas();

                expendedora1.mostrarEstado();
            } else {
                System.out.println("La máquina no cuenta con productos para vender \n" +
                        "Inténtelo en otro momento. ");
                operar = false;
            }
        }
    }

    public void tragarMoneda() {
        int moneda = 0;
        do {
            System.out.println("Se aceptan monedas de 10, 20 o 50 céntimos: ");
            System.out.println("Cantidad actual: " + (expendedora1.getMonedero() / 100.0));
            if (sc.hasNextInt()) {
                moneda = sc.nextInt();
                if (moneda == 10 || moneda == 20 || moneda == 50) {
                    expendedora1.setMonedero(expendedora1.getMonedero() + moneda);
                } else {
                    System.out.println("El valor de la moneda introducida no es correcto. ");
                }
            } else {
                System.out.println("Error en el tipo de dato.");
                sc.next();
            }
            System.out.println("Cantidad pendiente: " + (expendedora1.getPRECIO_PRODUCTO() - expendedora1.getMonedero()) / 100.0);

        } while (expendedora1.getMonedero() < expendedora1.getPRECIO_PRODUCTO());

    }

    public void vender() {
        // Mover precio producto de monedero a ganancias
        expendedora1.setMonedero(expendedora1.getMonedero() - expendedora1.getPRECIO_PRODUCTO());
        expendedora1.setGanancias(expendedora1.getGanancias() + expendedora1.getPRECIO_PRODUCTO());

        // Disminución existencias
        expendedora1.setStock(expendedora1.getStock() - 1);
        System.out.println("Recoja su " + expendedora1.getProducto());
    }

    public void devolverMonedas() {
        // Devolución cambio
        System.out.println("Recoja su cambio: " + (expendedora1.getMonedero() / 100.0) + "\n _ _ _ _ _ _ _ _ _ _");
        expendedora1.setMonedero(0);

    }
}
