import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] valores = new double[10];
        double soma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Informe o " + (i + 1) + "º valor:");
            valores[i] = scanner.nextDouble();
            soma = soma + valores[i];
        }

        System.out.println("Números informados:");
        for (int i = 0; i < 10; i++) {
            System.out.println(valores[i]);
        }

        double media = soma / 10;
        System.out.println("Média aritmética: " + media);
        scanner.close();
    }
}
