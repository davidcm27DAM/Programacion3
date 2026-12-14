package punteros;

public class Cuenta {

    private double saldo; //Representa el dinero que hay en la cuenta
    // Definir otros atributos si lo consideras necesario
    private Datos datosCuenta;
    private String contrasenya;

    // Escribir el constructor con parámetros
    public Cuenta(double saldo, Datos datosCuenta, String contrasenya) {
        setSaldo(saldo);
        setDatosCuenta(datosCuenta);
        setContrasenya(contrasenya);
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Datos getDatosCuenta() {
        return datosCuenta;
    }

    public void setDatosCuenta(Datos datosCuenta) {
        this.datosCuenta = datosCuenta;
    }

    public String getContrasenya() {
        return contrasenya;
    }

    public void setContrasenya(String contrasenya) {
        this.contrasenya = contrasenya;
    }

    /*Escribir el método toString para que nos visualice el nombre
                     y el dni del titular de la cuenta, así como el saldo
                     o dinero que hay en la misma*/

    @Override
    public String toString() {
        return "Cuenta{" +
                "datosCuenta=" + getDatosCuenta() + ' ' +
                ", saldo=" + getSaldo() +
                '}';
    }
}
