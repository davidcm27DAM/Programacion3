package cadenasCaracteres.cadenasCaracteresEj4;

public class CadenasCaracteres4 {

    public static void main(String[] args) {
        CadenasCaracteres4 interfaz = new CadenasCaracteres4();
        interfaz.run();
    }

    public void run() {
        StringBuffer cadena = new StringBuffer("Hoal Muuundo");
        System.out.println("Cadena: " + cadena);
        System.out.println("Cadena transformada: " + transformarCadena(cadena));
    }

    public StringBuffer transformarCadena(StringBuffer cadena) {
        cadena.replace(2, 4, "la");
        cadena.delete(6, 8);

        // Para reemplazar toda la cadena con un solo método:
        // cadena.replace(0, cadena.length(), "Hola Mundo");

        if (cadena.charAt(0) != '¡') {
            cadena.insert(0, '¡');
        }

        if (cadena.charAt(cadena.length() - 1) != '!') {
            cadena.append('!');
        }

        return cadena;
    }


}
