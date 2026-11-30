package ejercicioPunterosAfianzarTeoria;

public class Aprima {
    public Aprima() {
        Bprima objeto1=new Bprima();
        Cprima objeto2=new Cprima();
        objeto2.metodo2(objeto1);
    }
    public static void main (String[ ] args){
        Aprima interfaz=new Aprima();
    }
}
class Bprima {
    private int atributo1;
    public void metodo1() {
        System.out.println ("Estamos en el método 1");
    }
}
class Cprima {
    private int atributo2;
    public void metodo2(Bprima objeto1) {
        objeto1.metodo1();
    }
}
