package cuentasBancarias;

public class Cuenta {
    private static int contadorCuentas= 0;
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

    public Cuenta(){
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


    public boolean validarLogin(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Cuenta cuenta = (Cuenta) o;
        return getTitular().equals(cuenta.getTitular()) && getPassword().equals(cuenta.getPassword());
    }


}
