import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro valor:");
        double v1 = scanner.nextDouble();
        System.out.println("Informe o segundo valor:");
        double v2 = scanner.nextDouble();
        System.out.println("Informe o terceiro valor:");
        double v3 = scanner.nextDouble();

        if (v1 > v2 && v1 > v3) {
            System.out.println("Maior: " + v1);
        } else if (v2 > v1 && v2 > v3) {
            System.out.println("Maior: " + v2);
        } else {
            System.out.println("Maior: " + v3);
        }
        scanner.close();
    }
}
