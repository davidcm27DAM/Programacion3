package objetoPorParametro;

public class Principal {

    Libro primero;
    Libro segundo;
    public Principal(){
        primero = new Libro ("Oracle");
        segundo = new Libro ("Java");
    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();
        interfaz.run();
    }

    public void run(){
        primero.compararLibro(segundo);
    }
}
