import java.util.Scanner;

public class Exercicio06_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro valor:");
        double v1 = scanner.nextDouble();
        System.out.println("Informe o segundo valor:");
        double v2 = scanner.nextDouble();
        System.out.println("Informe o terceiro valor:");
        double v3 = scanner.nextDouble();
        System.out.println("Informe o quarto valor:");
        double v4 = scanner.nextDouble();

        double maior = v1;
        if (v2 > maior) {
            maior = v2;
        }
        if (v3 > maior) {
            maior = v3;
        }
        if (v4 > maior) {
            maior = v4;
        }

        System.out.println("Maior: " + maior);
        scanner.close();
    }
}
