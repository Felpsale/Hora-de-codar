import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o código do empregado:");
        int codigo = scanner.nextInt();
        System.out.println("Informe o ano de nascimento:");
        int anoNascimento = scanner.nextInt();
        System.out.println("Informe o ano de ingresso na empresa:");
        int anoIngresso = scanner.nextInt();

        int anoAtual = 2026;
        int idade = anoAtual - anoNascimento;
        int tempoTrabalho = anoAtual - anoIngresso;

        System.out.println("Código: " + codigo);
        System.out.println("Idade: " + idade);
        System.out.println("Tempo de trabalho: " + tempoTrabalho);

        if (idade >= 65 || tempoTrabalho >= 30 || (idade >= 60 && tempoTrabalho >= 25)) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Não requerer");
        }
        scanner.close();
    }
}
