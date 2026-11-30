import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o lado A:");
        double a = scanner.nextDouble();
        System.out.println("Informe o lado B:");
        double b = scanner.nextDouble();
        System.out.println("Informe o lado C:");
        double c = scanner.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Formam um triângulo.");
        } else {
            System.out.println("Não formam um triângulo.");
        }
        scanner.close();
    }
}
