package punteros;

import java.util.Scanner;

public class Arranque {
    public static Scanner sc = new Scanner(System.in);

    Cuenta cuenta1;

    public Arranque() {
        /*Invocará al método, introducirDatos*/
        /*Crear un objeto de la clase Cuenta. El valor del atributo saldo se
        puede introducir directamente como constante. No hace falta
        introducirlo por el teclado*/
        cuenta1 = new Cuenta(12.5, introducirDatos(), "1234");
    }

    public static void main(String[] args) {
        Arranque p = new Arranque();
        p.run();
    }

    public Datos introducirDatos() {
        /*Creará un objeto de la clase Datos. El valor de los atributos se
        introducirán por el teclado. Se debe utilizar un constructor con paso de
        parámetros*/
        System.out.println("Introducir nombre: ");
        String nombre = sc.next();
        System.out.println("Introducir nº dni: ");
        String dni = sc.next();
        return new Datos(nombre, dni);
    }

    public void run() {
        /*Invocará al método toString de la clase Cuenta para poder
        visualizar resultados*/
        System.out.println(cuenta1);
    }
}
