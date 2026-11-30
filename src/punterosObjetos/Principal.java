package punterosObjetos;

public class Principal {

    Alumno alum;
    Matricula ies;

    public Principal() {
        ies = new Matricula("dam1a", "123");
        alum = new Alumno(ies, "Pablo");


    }

    public void run(){
        System.out.println(alum.toString());
    }

    public static void main(String[] args) {
        Principal interfaz = new Principal();
        interfaz.run();
    }

}
