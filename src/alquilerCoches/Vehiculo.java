package alquilerCoches;

public class Vehiculo {
    private final String matricula;
    private final int numPlazas;
    private boolean reservado;
    private final Motor caracteristicasMotor;

    public Vehiculo(String matricula, int numPlazas, Motor caracteristicasMotor, boolean reservado) {
        this.matricula = matricula;
        this.numPlazas = numPlazas;
        this.caracteristicasMotor = caracteristicasMotor;
        this.reservado = reservado;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getNumPlazas() {
        return numPlazas;
    }

    public boolean isReservado() {
        return reservado;
    }

    public void setReservado(boolean reservado) {
        this.reservado = reservado;
    }

    public Motor getCaracteristicasMotor() {
        return caracteristicasMotor;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "matricula='" + getMatricula() + '\'' +
                ", numPlazas=" + getNumPlazas() +
                ", reservado=" + isReservado() +
                ", caracteristicasMotor=" + getCaracteristicasMotor() +
                '}';
    }
}




/*
b) Vehículo. Para nuestro entorno de trabajo, nos interesa que tenga los
siguientes atributos:
- Matrícula.
- Plazas: Nos dice el número de plazas que tiene el vehículo.
- Reservado: Nos dice si el coche está alquilado o no.
- Características del motor: Hace referencia al motor que tiene .

 */