public class Ejercicio2_SaludarEstudiante {
    public static void saludarEstudiante(String nombre, int edad) {
        System.out.println("Hola " + nombre + ", tienes " + edad + " años. ¡Bienvenido al curso!");
    }

    public static void main(String[] args) {
        saludarEstudiante("Miguel", 22);
    }
}
