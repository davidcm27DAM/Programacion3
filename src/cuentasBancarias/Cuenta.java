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

    public static int validarCantidad(String mensaje) {
        int cantidad = 0;

        System.out.println(mensaje);
        do {
            if (sc.hasNextInt()) {
                cantidad = sc.nextInt();
                if (cantidad < 1) {
                    System.out.println("El valor ha de ser superior a 0. ");
                }
            } else {
                System.out.println("Error en el tipo de dato. ");
                sc.next();
            }

        } while (cantidad < 1);
        return cantidad;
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
        int ingreso = validarCantidad("Introduzca la cantidad a ingresar: ");

        setSaldo(getSaldo() + ingreso);
        System.out.println("Se han ingresado " + ingreso + "€ en su cuenta. ");
    }

    public void transferir(Cuenta cuentaDestino) {
        int cantidad = validarCantidad("Introduzca la cantidad que quiere transferir: ");
        if (getSaldo() >= cantidad) {
            setSaldo(getSaldo() - cantidad);
            cuentaDestino.setSaldo(cuentaDestino.getSaldo() + cantidad);
            System.out.println("Cuenta destino: " + cuentaDestino.getNumeroCuenta() + "\n" +
                    "Cantidad de la transferencia: " + cantidad);
        } else {
            System.out.println("El saldo es insuficiente. ");
        }

    }

    public void reintegrar() {
        int cantidad = validarCantidad("Introduzca la cantidad que quiere retirar: ");

        if (cantidad > 0 && cantidad <= getSaldo()) {
            setSaldo(getSaldo() - cantidad);
            System.out.println("Recoja sus " + cantidad + "€. ");
        } else {
            System.out.println("Saldo insuficiente. ");
        }

    }

    public void cambiarClave() {
        String claveActual;
        String claveNueva;
        String claveNuevaCheck;

        System.out.println("Introduzca su clave actual: ");
        sc.nextLine();
        claveActual = sc.nextLine();
        if (getPassword().equals(claveActual)) {
            System.out.println("Introduzca su nueva clave: ");
            claveNueva = sc.nextLine();
            System.out.println("Introduzca la nueva clave para validarla: ");
            if (claveNueva.equals(sc.nextLine())) {
                setPassword(claveNueva);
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
