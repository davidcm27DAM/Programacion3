package alquilerCoches;

import java.util.Scanner;

public class Principal {
    public static Scanner sc = new Scanner(System.in);
    Vehiculo coche1;
    Vehiculo coche2;

    public Principal() {
        coche1 = new Vehiculo("3024JHT", 5, new Motor("Diesiel", 120), false);
        coche2 = new Vehiculo("2078HTL", 7, new Motor("Gasolina", 90), false);

    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();
        interfaz.run();

    }

    public void run() {
        while (true) {
            visualizarMenu();
            int opcionValida = elegirOpcion();
            ejecutarOpcion(opcionValida);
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
                    System.out.println("La opcion introducida no es válida. ");
                }
            } else {
                System.out.println("Error en el tipo de dato. ");
                sc.next();
            }
        } while (opcion != 1 && opcion != 2);

        return opcion;
    }

    public void ejecutarOpcion(int opcion) {
        if (opcion == 1) {
            Vehiculo alquiler = meterPlazas();
            if (alquiler == null) {
                System.out.println("No hay coche disponible para alquilar. ");
            } else {
                alquiler.setReservado(true);
                System.out.println(alquiler);
                System.out.println("Se ha reservado el vehículo ");
            }
        } else {
            System.out.println("Introduzca la matrícula del coche a devolver: ");
            String matricula = sc.next();
            if (matricula.equalsIgnoreCase(coche1.getMatricula()) && coche1.isReservado() == true){
                coche1.setReservado(false);
                System.out.println(coche1);
                System.out.println("Su devolución ha sido tramitada. ");
            } else if (matricula.equalsIgnoreCase(coche2.getMatricula()) && coche2.isReservado() == true){
                coche2.setReservado(false);
                System.out.println(coche2);
                System.out.println("Su devolución ha sido tramitada. ");
            } else {
                System.out.println("La matrícula introducida no se corresponde con ningún coche alquilado. ");
            }
        }
    }

    public Vehiculo meterPlazas() {
        System.out.println("Introduzca el número de plazas que desea: ");
        int numPlazas = validarNumPlazas();
        if (numPlazas == coche1.getNumPlazas()) {
            return coche1;
        } else if (numPlazas == coche2.getNumPlazas()) {
            return coche2;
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