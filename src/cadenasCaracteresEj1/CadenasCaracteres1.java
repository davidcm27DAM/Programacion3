package cadenasCaracteresEj1;

import java.util.Scanner;

public class CadenasCaracteres1 {
    public static Scanner sc = new Scanner(System.in);
    String cadena;


    public static void main(String[] args) {
        CadenasCaracteres1 interfaz = new CadenasCaracteres1();
        interfaz.run();
    }

    public void run(){
        while (!cadena.equalsIgnoreCase("fin")) {
            cadena = introducirCadena();
            if (!cadena.equalsIgnoreCase("fin")){
                //a) visualizar su longitud - todo: método calcularLongitud

                //b) toUpperCase - todo: método convertirMayúsculas

                //c) toLowerCase - todo: métodoConvertirMinusculas

                //d) sacar subcadena posiciones 1 y 3

                //e) todo: método contarCaracteres
            }
        }
        System.out.println("Fin del programa.");
    }

    public String introducirCadena(){
        System.out.println("Introduce una cadena de texto: ");
        return sc.next();
    }
}
