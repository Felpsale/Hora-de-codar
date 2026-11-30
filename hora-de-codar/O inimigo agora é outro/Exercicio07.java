import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro valor:");
        double v1 = scanner.nextDouble();
        System.out.println("Informe o segundo valor:");
        double v2 = scanner.nextDouble();
        System.out.println("Informe o terceiro valor:");
        double v3 = scanner.nextDouble();

        double soma;
        if (v1 < v2 && v1 < v3) {
            soma = v2 + v3;
        } else if (v2 < v1 && v2 < v3) {
            soma = v1 + v3;
        } else {
            soma = v1 + v2;
        }

        System.out.println("Soma dos dois maiores: " + soma);
        scanner.close();
    }
}
