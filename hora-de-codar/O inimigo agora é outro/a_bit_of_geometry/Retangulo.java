import java.util.Scanner;

public class Retangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe a base do retângulo:");
        double base = scanner.nextDouble();
        System.out.println("Informe a altura do retângulo:");
        double altura = scanner.nextDouble();
        double area = base * altura;
        System.out.println("Área do retângulo: " + area);
        scanner.close();
    }
}
