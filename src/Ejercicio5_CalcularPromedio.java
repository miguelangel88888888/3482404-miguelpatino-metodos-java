public class Ejercicio5_CalcularPromedio {
    public static double calcularPromedio(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }

    public static void main(String[] args) {
        System.out.println("Promedio individual: " + calcularPromedio(4.5, 3.8));
        double[] grupo = {4.0, 3.5, 5.0, 4.2};
        System.out.println("Promedio del grupo: " + calcularPromedio(grupo));
    }
}

