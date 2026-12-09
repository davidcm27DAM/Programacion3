package cuentasBancarias;

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    Cuenta marta;
    Cuenta julio;

    public Main() {
        marta = new Cuenta("marta", "1234");
        julio = new Cuenta("julio", "5678");
    }

    public static void main(String[] args) {
        Main interfaz = new Main();
        interfaz.run();
    }


    public void run() {
        Cuenta cuentaOperar;
        do {
            cuentaOperar = identificarClave();
            if (cuentaOperar == null) {
                System.out.println("Clave errónea. ");
            }
        } while (cuentaOperar == null);

        elegirOperacion(cuentaOperar);

        System.out.println("Finalizando ejecución. ");
    }


    public Cuenta identificarClave() {
        System.out.println("Introduzca el nombre del titular: ");
        String titular = sc.nextLine();
        System.out.println("Introduzca el PIN: ");
        String password = sc.nextLine();

        if (marta.getTitular().equals(titular) && marta.getPassword().equals(password)) {
            return marta;
        } else if (julio.getTitular().equals(titular) && julio.getPassword().equals(password)) {
            return julio;
        } else {
            return null;
        }
    }


    public void elegirOperacion(Cuenta cuentaOperador) {
        int opcion = 0;
        do {
            visualizarMenu();
            opcion = meterOpcion();
            switch (opcion) {
                case 1:
                    cuentaOperador.ingresar();
                    break;
                case 2:
                    Cuenta cuentaDestino;
                    System.out.println("Elija la cuenta de destino: ");
                    String numCuentaDestino = sc.next();
                    if (numCuentaDestino.equalsIgnoreCase(marta.getNumeroCuenta())){
                        cuentaDestino = marta;
                    } else if (numCuentaDestino.equalsIgnoreCase(julio.getNumeroCuenta())){
                        cuentaDestino = julio;
                    } else {
                        cuentaDestino = null;
                        System.out.println("El numero de cuenta introducido no existe. ");
                    }

                    if (cuentaDestino != null){
                        cuentaOperador.transferir(cuentaDestino);
                    }

                    break;
                case 3:
                    cuentaOperador.reintegrar();
                    break;
                case 4:
                    cuentaOperador.cambiarClave();
                    break;
                case 5:
                    cuentaOperador.conocerSaldo();
                    break;
                case 6:
                    System.out.println("Gracias por utilizar nuestros servicios. ");
                    break;
            }
        } while (opcion != 6);

    }


    public int meterOpcion() {
        int opcion = 0;
        do {
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                if (opcion < 1 || opcion > 6) {
                    System.out.println("El número indicado no es una opción del menú. ");
                }
            } else {
                System.out.println("Error en la introducción de datos. Vuelva a intentarlo. ");
                sc.next();
                visualizarMenu();
            }
        } while (opcion < 1 || opcion > 6);

        return opcion;
    }


    public void visualizarMenu() {
        System.out.println("Seleccione la operación que quiere llevar a cabo \n1. Ingresar dinero \n2. Realizar transferencia \n" +
                "3. Reintegrar o retirar dinero \n4. Cambiar clave \n5. Conocer saldo \n" +
                "6. Salir");

    }

}
