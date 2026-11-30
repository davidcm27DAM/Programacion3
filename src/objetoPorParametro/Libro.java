package objetoPorParametro;

public class Libro {

    private String titulo;

    public Libro (String titulo){
        this.titulo=titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void compararLibro(Libro libro2){
        if(getTitulo().equalsIgnoreCase(libro2.getTitulo())){
            System.out.println("Los libros tienen el mismo título. ");
        } else {
            System.out.println("Los libros tienen distinto título. ");
        }
    }
}
