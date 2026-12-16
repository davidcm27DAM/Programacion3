package cadenasCaracteres.cadenasCaracteresEj1;

import java.util.Scanner;

public class CadenasCaracteres1 {
    public static final int MAX_SUBSTRING = 4;
    public static final int MIN_SUBSTRING = 1;
    public static Scanner sc = new Scanner(System.in);
    String cadena;


    public static void main(String[] args) {
        CadenasCaracteres1 interfaz = new CadenasCaracteres1();
        interfaz.run();
    }

    public void run() {
        cadena = introducirCadena();
        while (!cadena.equalsIgnoreCase("fin")) {

            //a) visualizar su longitud
            System.out.println("Longitud: " + calcularLongitud());

            //b) toUpperCase
            convertirMayusculas();

            //c) toLowerCase
            convertirMinusculas();

            //d) sacar subcadena posiciones 1 y 3
            sacarSubcadena();

            //e) todo: método contarCaracteres
            System.out.println("El carácter aparece en " + cadena + " un total de " + contarCaracteres(introducirCaracter()) + " veces.");

            cadena = introducirCadena();

        }
        System.out.println("Fin del programa.");
    }

    public String introducirCadena() {
        System.out.println("Introduce una cadena de texto: ");
        return sc.nextLine();
    }

    public int calcularLongitud() {
        return cadena.length();
    }

    public void convertirMayusculas() {
        System.out.println("Mayúsculas: " + cadena.toUpperCase());
    }

    public void convertirMinusculas() {
        System.out.println("Minúsculas: " + cadena.toLowerCase());
    }

    public void sacarSubcadena() {
        if (cadena.length() < MAX_SUBSTRING) {
            System.out.println("La cadena es demasiado corta para los valores" + " anotados.");
        } else {
            System.out.println("Subcadena: " + cadena.substring(MIN_SUBSTRING, MAX_SUBSTRING));
        }
    }

    public int contarCaracteres(char caracter) {
        int contador = 0;

        int indice = cadena.indexOf(caracter);
        while (indice != -1) {
            contador++;
            indice = cadena.indexOf(caracter, indice + 1);
        }
        return contador;
    }

    public char introducirCaracter() {
        System.out.println("Introduce un carácter de la cadena: ");
        return sc.nextLine().charAt(0);
    }
}
