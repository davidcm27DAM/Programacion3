package punteros;

public class Datos {

    private String dni; //dni del titular de la cuenta
    private String nombre; //nombre del titular de la cuenta

    //Escribir el constructor con parámetros
    public Datos(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    //Escribir los métodos get y set
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Datos{" +
                "dni='" + getDni() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                '}';
    }
}
