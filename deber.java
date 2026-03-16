import java.util.Scanner;

public class AreaRectangulo {

    public static double calcularArea(double base, double altura) {
        double area = base * altura;
        return area;
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la base del rectángulo: ");
        double base = entrada.nextDouble();

        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = entrada.nextDouble();

        double resultado = calcularArea(base, altura);

        System.out.println("El área del rectángulo es: " + resultado);

        entrada.close();
    }
}