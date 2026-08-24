public class Ejercicio7_PromedioClase {
    public static double calcularPromedioClase(double[] calificaciones) {
        double suma = 0;
        for (double c : calificaciones) suma += c;
        return suma / calificaciones.length;
    }

    public static void main(String[] args) {
        double[] notas = {3.5, 4.0, 4.8, 5.0};
        System.out.println("Promedio general del grupo: " + calcularPromedioClase(notas));
    }
}
