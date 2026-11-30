import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o seu nome:");
        String nome = scanner.nextLine();
        System.out.println("Informe a sua idade:");
        int idade = scanner.nextInt();
        System.out.println("Olá, " + nome + ", sua idade é " + idade);
        scanner.close();
    }
}
