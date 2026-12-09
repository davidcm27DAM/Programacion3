package alquilerCoches;

import static alquilerCoches.Principal.sc;

public class Vehiculo {
    private static int cochesDisponibles = 0;
    private String matricula;
    private int numPlazas;
    private Motor caracteristicasMotor;
    private boolean reservado; // true = coche está alquilado

    public Vehiculo(String matricula, int numPlazas, Motor caracteristicasMotor) {
        cochesDisponibles++;
        this.matricula = matricula;
        this.numPlazas = numPlazas;
        this.caracteristicasMotor = caracteristicasMotor;
        setReservado(false);
    }

    public Vehiculo(String matricula, int numPlazas, String tipoMotor, int potenciaMotor) {
        cochesDisponibles++;
        this.matricula = matricula;
        this.numPlazas = numPlazas;
        setCaracteristicasMotor(new Motor(tipoMotor, potenciaMotor));
        setReservado(false);
    }

    public Vehiculo(){
    }

    public static int getCochesDisponibles() {
        return cochesDisponibles;
    }

    public static void setCochesDisponibles(int cochesDisponibles) {
        Vehiculo.cochesDisponibles = cochesDisponibles;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getNumPlazas() {
        return numPlazas;
    }

    public void setNumPlazas(int numPlazas) {
        this.numPlazas = numPlazas;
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

    public void setCaracteristicasMotor(Motor caracteristicasMotor) {
        this.caracteristicasMotor = caracteristicasMotor;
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

    public void alquilarCoche() {
        if (Vehiculo.getCochesDisponibles() < 1) {
            System.out.println("Todos los vehiculos están reservados, lo sentimos. ");
        } else {
            if (this == null) {
                System.out.println("No hay coche disponible para alquilar " +
                        "con esas características.");
            } else {
                setReservado(true);
                System.out.println(this);
                System.out.println("Se ha reservado el vehículo ");
                Vehiculo.setCochesDisponibles(Vehiculo.getCochesDisponibles() - 1);
            }
        }
    }

    public void devolverCoche() {
        if (isReservado()) {
            setReservado(false);
            System.out.println(this);
            System.out.println("Su devolución ha sido tramitada. ");
            Vehiculo.setCochesDisponibles(Vehiculo.getCochesDisponibles() + 1);
        } else {
            System.out.println("La matrícula introducida no se corresponde con ningún coche alquilado. ");
        }
    }
}




/*
b) Vehículo. Para nuestro entorno de trabajo, nos interesa que tenga los
siguientes atributos:
- Matrícula.
- Plazas: Nos dice el número de plazas que tiene el vehículo.
- Reservado: Nos dice si el coche está alquilado o no.
- Características del motor: Hace referencia al motor que tiene.

 */