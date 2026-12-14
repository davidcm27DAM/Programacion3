package alquilerCoches;

public class Motor {
    private String tipo;
    private int potencia;


    public Motor(String tipo, int potencia) {
        this.tipo = tipo;
        this.potencia = potencia;
    }

    public Motor() {
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        return "Motor{" +
                "tipoMotor='" + getTipo() + '\'' +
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