package cadenasCaracteres;

public class Teoria {
    public static void main(String[] args) {
        /*
        El StringBuffer usa memoria dinámica y el espacio de memoria se reserva
        sobre la que se está utilizando
        */

        StringBuffer uno = new StringBuffer(); // 16 caracteres por defecto
        StringBuffer dos = new StringBuffer(20); // indica el número de caracteres
        StringBuffer tres = new StringBuffer("Una cadena de caracteres");// 16 + length del string

    }
}
