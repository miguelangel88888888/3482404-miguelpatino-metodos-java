public class Ejercicio4_EsPar {
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        int n = 7;
        System.out.println("¿El número " + n + " es par? " + esPar(n));
    }
}

