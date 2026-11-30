package ejercicioPunterosAfianzarTeoria;

public class Abeta {
    public Abeta() {
        Bbeta objeto1 = new Bbeta();
        System.out.println(objeto1.getObjeto2().getCapacidad());
    }

    public static void main(String[] args) {
        Abeta interfaz = new Abeta();
    }
}

class Bbeta {
    private Cbeta objeto2 = new Cbeta();
    private int precio = 3;

    public Cbeta getObjeto2() {return objeto2;}
}

class Cbeta {
    private int capacidad = 10;

    public int getCapacidad() {
        return capacidad;
    }

}
