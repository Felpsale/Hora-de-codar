import java.util.Scanner;

public class Quadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o lado do quadrado:");
        double lado = scanner.nextDouble();
        double area = lado * lado;
        System.out.println("Área do quadrado: " + area);
        scanner.close();
    }
}
