import java.util.Scanner;

public class Circulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o raio do círculo:");
        double raio = scanner.nextDouble();
        double area = Math.PI * raio * raio;
        System.out.println("Área do círculo: " + area);
        scanner.close();
    }
}
