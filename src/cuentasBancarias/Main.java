package cuentasBancarias;

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    Cuenta marta;
    Cuenta julio;

    public Main() {
        marta = new Cuenta("marta", "1234");
        julio = new Cuenta("Julio", "5678");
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

    }

    public Cuenta identificarClave() {
        System.out.println("Introduzca el nombre del titular: ");
        String titular = sc.nextLine();
        System.out.println("Introduzca el PIN: ");
        String password = sc.nextLine();

        Cuenta login = new Cuenta(titular, password);
        if (login.validarLogin(marta)) {
            return marta;
        } else if (login.validarLogin(julio)) {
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
                    ingresar(cuentaOperador);
                    break;
                case 2:
                    realizarTransferencia(cuentaOperador);
                    break;
                case 3:
                    reintegrar(cuentaOperador);
                    break;
                case 4:
                    cambiarClave(cuentaOperador);
                    break;
                case 5:
                    conocerSaldo(cuentaOperador);
                    break;
                case 6:
                    System.out.println("Gracias por utilizar nuestros servicios. ");
                    break;
            }
        } while (opcion != 6);

        System.out.println("Finalizando ejecución. ");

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

    public void ingresar(Cuenta operador) {
        int ingreso = 0;

        System.out.println("Introduzca la cantidad a ingresar: ");
        ingreso = validarCantidad();

        operador.setSaldo(operador.getSaldo() + ingreso);
        System.out.println("Se han ingresado " + ingreso + "€ en su cuenta. ");


    }

    public int validarCantidad() {
        int cantidad = 0;
        do {
            if (sc.hasNextInt()) {
                cantidad = Math.abs(sc.nextInt());
            } else {
                System.out.println("Error en el tipo de dato. ");
                sc.next();
            }

        } while (cantidad < 0);
        return cantidad;
    }

    public void realizarTransferencia(Cuenta operador) {

        System.out.println("Indique el número de cuenta de destino: ");
        String numeroCuentaDestino = sc.nextLine();


        System.out.println("Introduce la cantidad a transferir: ");
        int cantidad = validarCantidad();


    }

    public void reintegrar(Cuenta operador) {
        int cantidad = 0;

        System.out.println("Introduzca la cantidad que quiere retirar");
        cantidad = validarCantidad();
        if (cantidad > 0 ){
            operador.setSaldo(operador.getSaldo() - cantidad);
            System.out.println("Recoja sus " + cantidad + "€. ");
        }

    }

    public void cambiarClave(Cuenta operador) {
        String clave;
        String check;
        String claveActual;
        System.out.println("Introduzca su clave actual: ");
        sc.nextLine();
        claveActual = sc.nextLine();
        if (operador.getPassword().equals(claveActual)) {
            System.out.println("Introduzca su nueva clave: ");
            clave = sc.nextLine();
            System.out.println("Introduzca la nueva clave para validarla: ");
            check = sc.nextLine();
            if (clave.equals(check)) {
                operador.setPassword(check);
            } else {
                System.out.println("Error en la validación de la clave. " +
                        "\nOperación cancelada. ");
            }
        } else {
            System.out.println("La clave introducida no coincide con la clave actual. " +
                    "\nOperación cancelada");
        }

    }

    public void conocerSaldo(Cuenta operador){
        System.out.println("Su saldo actual es: "+ operador.getSaldo()+"€. ");
    }
}
