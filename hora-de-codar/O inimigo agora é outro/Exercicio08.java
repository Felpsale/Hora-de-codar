import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro valor:");
        double v1 = scanner.nextDouble();
        System.out.println("Informe o segundo valor:");
        double v2 = scanner.nextDouble();

        while (v2 <= 0) {
            System.out.println("Valor inválido. Informe um valor maior que zero:");
            v2 = scanner.nextDouble();
        }

        double resultado = v1 / v2;
        System.out.println("Resultado da divisão: " + resultado);
        scanner.close();
    }
}
