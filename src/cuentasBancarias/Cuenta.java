package cuentasBancarias;

import static cuentasBancarias.Main.sc;

public class Cuenta {
    private static int contadorCuentas = 0;
    private String numeroCuenta;
    private String titular;
    private String password;
    private int saldo;


    public Cuenta(String titular, String password) {
        this.titular = titular;
        this.password = password;
        this.numeroCuenta = String.valueOf(++contadorCuentas);
        setSaldo(0);
    }

    public Cuenta() {
    }

    public static int getContadorCuentas() {
        return contadorCuentas;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }


    public void ingresar() {
        System.out.println("Introduzca la cantidad a ingresar: ");
        int ingreso = validarCantidad();

        setSaldo(getSaldo() + ingreso);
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

    public void transferir() {

        System.out.println("Indique el número de cuenta de destino: ");
        String numeroCuentaDestino = sc.nextLine();

        System.out.println("Introduce la cantidad a transferir: ");
        int cantidad = validarCantidad();

    }

    public void reintegrar() {
        int cantidad = 0;

        System.out.println("Introduzca la cantidad que quiere retirar");
        cantidad = validarCantidad();
        if (cantidad > 0) {
            setSaldo(getSaldo() - cantidad);
            System.out.println("Recoja sus " + cantidad + "€. ");
        }

    }

    public void cambiarClave() {
        String claveActual;
        String clave;
        String check;

        System.out.println("Introduzca su clave actual: ");
        sc.nextLine();
        claveActual = sc.nextLine();
        if (getPassword().equals(claveActual)) {
            System.out.println("Introduzca su nueva clave: ");
            clave = sc.nextLine();
            System.out.println("Introduzca la nueva clave para validarla: ");
            check = sc.nextLine();
            if (clave.equals(check)) {
                setPassword(check);
            } else {
                System.out.println("Error en la validación de la clave. " +
                        "\nOperación cancelada. ");
            }
        } else {
            System.out.println("La clave introducida no coincide con la clave actual. " +
                    "\nOperación cancelada");
        }

    }

    public void conocerSaldo() {
        System.out.println("Su saldo actual es: " + getSaldo() + "€. ");
    }


}
