package ejercicioPunterosAfianzarTeoria;

public class Abeta {
    public Abeta() {
        Bbeta objeto1 = new Bbeta();
        System.out.println(objeto1.objeto2.getCapacidad());
    }

    public static void main(String[] args) {
        Abeta interfaz = new Abeta();
    }
}

class Bbeta {
    Cbeta objeto2 = new Cbeta();
    private int precio = 3;
}

class Cbeta {
    private int capacidad = 10;

    public int getCapacidad() {
        return capacidad;
    }

}
