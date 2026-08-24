public class Ejercicio6_Estudiante {
    double nota;

    public Ejercicio6_Estudiante(double nota) {
        this.nota = nota;
    }

    public void mostrarBoletin() {
        System.out.println("La nota del estudiante es: " + this.nota);
    }

    public static void compararNotas(double n1, double n2) {
        if (n1 > n2)
            System.out.println("La primera nota es mayor.");
        else if (n1 < n2)
            System.out.println("La segunda nota es mayor.");
        else
            System.out.println("Ambas notas son iguales.");
    }

    public static void main(String[] args) {
        Ejercicio6_Estudiante e1 = new Ejercicio6_Estudiante(4.3);
        e1.mostrarBoletin();
        compararNotas(4.3, 3.9);
    }
}

