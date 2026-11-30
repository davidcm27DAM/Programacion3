package punterosObjetos;

public class Alumno {

    private Matricula datos;
    private String nombre;

    public Alumno(Matricula matricula, String nombre) {
        this.datos = matricula;
        this.nombre = nombre;
    }

    public Alumno(){
        this(null, null);
    }

    public Matricula getDatos() {
        return datos;
    }

    public void setDatos(Matricula datos) {
        this.datos = datos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String toString(){
        return ("El alumno "+ getNombre()+" está matriculado en el curso "+
                datos.getCurso()+ " con expediente " +datos.getExpediente());
    }
}
