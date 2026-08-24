public class Ejercicio8_TablaMultiplicar {
    public static int[] generarTablaMultiplicar(int numero) {
        int[] tabla = new int[10];
        for (int i = 0; i < 10; i++) {
            tabla[i] = numero * (i + 1);
        }
        return tabla;
    }

    public static void main(String[] args) {
        int[] resultado = generarTablaMultiplicar(5);
        System.out.println("Tabla de multiplicar del 5:");
        for (int valor : resultado) System.out.println(valor);
    }
}

