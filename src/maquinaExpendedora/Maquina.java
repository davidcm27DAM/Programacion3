package maquinaExpendedora;

public class Maquina {

    private final int PRECIO_PRODUCTO = 90;
    private String producto;
    private int stock;
    private int monedero;
    private int ganancias;

    public Maquina(String producto, int stock) {
        setProducto(producto);
        setStock(Math.abs(stock));
        setMonedero(0);
        setGanancias(0);
    }

    public Maquina() {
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


}
