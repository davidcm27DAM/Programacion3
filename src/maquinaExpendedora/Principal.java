package maquinaExpendedora;

import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);
    Maquina expendedora1;

    public Principal() {

        expendedora1 = new Maquina(50);
    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();
        interfaz.run();

    }

    public void run() {
        boolean operar = true;
        while (operar) {
            if (expendedora1.getStock() > 0) {
                System.out.println("Introduzca monedas hasta alcanzar " + expendedora1.getPRECIO_PRODUCTO() +
                        " céntimos para comprar " + expendedora1.getProducto());

                expendedora1.tragarMoneda();
                expendedora1.vender();

                if (expendedora1.getMonedero() > 0){
                    expendedora1.devolverMonedas();
                }

                expendedora1.mostrarEstado();
            } else {
                System.out.println("La máquina no cuenta con productos para vender \n" +
                        "Inténtelo en otro momento. ");
                operar = false;
            }
        }
    }


}
