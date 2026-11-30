import java.util.Scanner;

public class Trapezio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe a base maior do trapézio:");
        double baseMaior = scanner.nextDouble();
        System.out.println("Informe a base menor do trapézio:");
        double baseMenor = scanner.nextDouble();
        System.out.println("Informe a altura do trapézio:");
        double altura = scanner.nextDouble();
        double area = ((baseMaior + baseMenor) * altura) / 2;
        System.out.println("Área do trapézio: " + area);
        scanner.close();
    }
}
