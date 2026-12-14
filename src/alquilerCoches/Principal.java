package alquilerCoches;

import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);
    Vehiculo coche5;
    Vehiculo coche7;

    public Principal() {
        coche5 = new Vehiculo("3024JHT", 5, "diesel", 120);
        coche7 = new Vehiculo("2078HTL", 7, "gasolina", 90);
    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();
        interfaz.run();
    }

    public void run() {
        while (true) {
            visualizarMenu();
            ejecutarOpcion(elegirOpcion());
        }
    }

    public void visualizarMenu() {
        System.out.println("""
                Elija una opción:\s
                1. Alquilar coche\s
                2. Devolver coche""");
    }

    public int elegirOpcion() {
        int opcion = 0;

        do {
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                if (opcion != 1 && opcion != 2) {
                    System.out.println("La opción introducida no es válida. ");
                }
            } else {
                System.out.println("Error en el tipo de dato. ");
                sc.next();
            }
        } while (opcion != 1 && opcion != 2);

        return opcion;
    }

    public void ejecutarOpcion(int opcion) {
        Vehiculo alquilar = null;
        switch (opcion) {
            case 1:
                alquilar = meterPlazas();
                alquilar.alquilarCoche();
                break;
            case 2:
                alquilar = introducirMatricula();
                if (alquilar != null) {
                    alquilar.devolverCoche();
                }
                break;
            default:
                System.out.println("La opción introducida no es válida. ");
        }

    }


    public Vehiculo meterPlazas() {
        System.out.println("Introduzca el número de plazas que desea: ");
        int numPlazas = validarNumPlazas();
        if (numPlazas == coche5.getNumPlazas()) {
            return coche5;
        } else if (numPlazas == coche7.getNumPlazas()) {
            return coche7;
        } else {
            return null;
        }

    }

    public int validarNumPlazas() {
        int opcion = 0;
        boolean continuar = false;

        do {
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                continuar = true;
            } else {
                System.out.println("Error en el tipo de dato. \n" +
                        "Introduzca un número entero. ");
                sc.next();
            }

        } while (!continuar);

        return opcion;
    }

    public Vehiculo introducirMatricula() {
        System.out.println("Introduzca el código de matrícula: ");
        String matricula = sc.next();
        if (matricula.equalsIgnoreCase(coche5.getMatricula())) {
            return coche5;
        } else if (matricula.equalsIgnoreCase(coche7.getMatricula())) {
            return coche7;
        } else {
            System.out.println("La matrícula introducida no corresponde con ningún vehículo. ");
            return null;
        }
    }
}





/*
a) Principal. Nos permite diseñar la interface de usuario.
Implementará los métodos siguientes:
 visualizarMenu: nos permitirá visualizar un menú con dos
opciones:
- Alquilar coche
- Devolver coche
 elegirOpcion: permitirá elegir una de las 2 opciones del menú (hay
que validar).
 ejecutarOpcion: en el caso de que un usuario quiera alquilar un
coche, debe poder elegir si quiere alquilar el de 5 o el de 7 plazas (se
hará a través de un método al que llamaremos meter_plazas). Si
tenemos ese coche disponible, debemos visualizar por pantalla sus
características. En caso contrario, habrá que informar al usuario que
no hay coche disponible para alquilar.
En el caso de que un usuario quiera devolver un coche, debemos
visualizar por pantalla las características del coche devuelto.
 */