package cadenasCaracteres.cadenasCaracteresEj2;

import java.util.Scanner;

public class CadenasCaracteres2 {
    public static Scanner sc = new Scanner(System.in);
    String palabra1;
    String palabra2;
    String palabra3;
    String palabra4;

    public static void main(String[] args) {
        CadenasCaracteres2 interfaz = new CadenasCaracteres2();
        interfaz.run();
    }

    public void run(){
        palabra1 = introducirPalabra();
        palabra2 = introducirPalabra();
        palabra3 = introducirPalabra();
        palabra4 = introducirPalabra();

        construirTriangulo(palabra1);
        construirTriangulo(palabra2);
        construirTriangulo(palabra3);
        construirTriangulo(palabra4);


    }

    public String introducirPalabra(){
        System.out.println("Introduce una palabra: ");
        String palabra= sc.next();
        System.out.println("Primer carácter: "+ obtenerPrimera(palabra)+
                "\nÚltimo carácter: "+obtenerUltima(palabra));
        return palabra;
    }

    public char obtenerPrimera(String palabra){
        return palabra.charAt(0);
    }

    public char obtenerUltima(String palabra){
        return palabra.charAt(palabra.length() -1);
    }

    public void construirTriangulo(String palabra){
        for (int i=1; i<=palabra.length(); i++){
            System.out.println(palabra.substring(0, i));
        }
    }
}
