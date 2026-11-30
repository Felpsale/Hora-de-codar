import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro número inteiro:");
        int n1 = scanner.nextInt();
        System.out.println("Informe o segundo número inteiro:");
        int n2 = scanner.nextInt();

        int soma = 0;
        int quantidade = 0;

        for (int i = n1; i <= n2; i++) {
            soma = soma + i;
            quantidade++;
        }

        double media = (double) soma / quantidade;
        System.out.println("Média aritmética: " + media);
        scanner.close();
    }
}
