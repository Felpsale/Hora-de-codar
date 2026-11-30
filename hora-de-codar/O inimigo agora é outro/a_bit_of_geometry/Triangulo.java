import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe a base do triângulo:");
        double base = scanner.nextDouble();
        System.out.println("Informe a altura do triângulo:");
        double altura = scanner.nextDouble();
        double area = (base * altura) / 2;
        System.out.println("Área do triângulo: " + area);
        scanner.close();
    }
}
