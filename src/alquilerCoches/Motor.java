package alquilerCoches;

public class Motor {
    private final String tipoMotor;
    private final int potencia;


    public Motor(String tipoMotor, int potencia) {
        this.tipoMotor = tipoMotor;
        this.potencia = potencia;
    }

    public String getTipoMotor() {
        return tipoMotor;
    }

    public int getPotencia() {
        return potencia;
    }

    @Override
    public String toString() {
        return "Motor{" +
                "tipoMotor='" + getTipoMotor() + '\'' +
                ", potencia=" + getPotencia() +
                '}';
    }
}





/*
c) Motor: Tendrá los siguientes atributos:
- Tipo: Nos dice el tipo de motor (gasolina, diesel...).
- Potencia: CV que tiene el coche.
Nota: Cada clase tendrá los métodos que consideremos necesarios
 */