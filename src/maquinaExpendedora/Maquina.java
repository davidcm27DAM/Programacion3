package maquinaExpendedora;

import static maquinaExpendedora.Principal.sc;

public class Maquina {

    private final int PRECIO_PRODUCTO;
    private String producto;
    private int stock;
    private int monedero;
    private int ganancias;

    public Maquina(int stock) {
        PRECIO_PRODUCTO = 90;
        setProducto("pañuelo");
        setStock(Math.abs(stock));
        setMonedero(0);
        setGanancias(0);
    }

    public Maquina() {
        PRECIO_PRODUCTO = 90;
        producto = "pañuelos";
        stock = 50;
        monedero = 0;
        ganancias = 0;
    }

    public int getPRECIO_PRODUCTO() {
        return PRECIO_PRODUCTO;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getMonedero() {
        return monedero;
    }

    public void setMonedero(int monedero) {
        this.monedero = monedero;
    }

    public int getGanancias() {
        return ganancias;
    }

    public void setGanancias(int ganancias) {
        this.ganancias = ganancias;
    }

    @Override
    public String toString() {
        return "Maquina{" +
                "precioPaquete=" + PRECIO_PRODUCTO +
                ", producto='" + producto + '\'' +
                ", stock=" + stock +
                ", monedero=" + monedero +
                ", ganancias=" + ganancias +
                '}';
    }

    public void mostrarEstado() {
        System.out.println("------ Estado de la máquina ------");
        System.out.println("Producto:    " + producto);
        System.out.println("Precio:      " + PRECIO_PRODUCTO);
        System.out.println("Existencias: " + stock);
        System.out.println("Ganancias:   " + ganancias);
        System.out.println("----------------------------------");
    }

    public void tragarMoneda() {
        int moneda = 0;
        do {
            System.out.println("Se aceptan monedas de 10, 20 o 50 céntimos: ");
            System.out.println("Cantidad actual: " + (getMonedero() / 100.0));
            if (sc.hasNextInt()) {
                moneda = sc.nextInt();
                if (moneda == 10 || moneda == 20 || moneda == 50) {
                    setMonedero(getMonedero() + moneda);
                } else {
                    System.out.println("El valor de la moneda introducida no es correcto. ");
                }
            } else {
                System.out.println("Error en el tipo de dato.");
                sc.next();
            }
            System.out.println("Cantidad pendiente: " + (getPRECIO_PRODUCTO() - getMonedero()) / 100.0);

        } while (getMonedero() < getPRECIO_PRODUCTO());

    }

    public void vender() {
        // Mover precio producto de monedero a ganancias
        setMonedero(getMonedero() - getPRECIO_PRODUCTO());
        setGanancias(getGanancias() + getPRECIO_PRODUCTO());

        // Disminución existencias
        setStock(getStock() - 1);
        System.out.println("Recoja su " + getProducto());
    }

    public void devolverMonedas() {
        // Devolución cambio
        System.out.println("Recoja su cambio: " + (getMonedero() / 100.0) + "\n _ _ _ _ _ _ _ _ _ _");
        setMonedero(0);

    }


}
