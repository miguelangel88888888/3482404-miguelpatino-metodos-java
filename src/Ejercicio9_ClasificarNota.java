public class Ejercicio9_ClasificarNota {
    public static String clasificarNota(double nota) {
        if (nota < 3.0) return "Reprobado";
        else if (nota < 4.5) return "Aprobado";
        else return "Excelente";
    }

    public static void main(String[] args) {
        System.out.println("La nota 4.8 es: " + clasificarNota(4.8));
    }
}
