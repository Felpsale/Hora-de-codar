import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int aprovados = 0;
        String resposta = "S";

        while (resposta.equalsIgnoreCase("S")) {
            double soma = 0;
            for (int i = 1; i <= 6; i++) {
                System.out.println("Informe a " + i + "ª nota:");
                double nota = scanner.nextDouble();
                soma = soma + nota;
            }

            double media = soma / 6;
            System.out.println("Média final: " + media);

            if (media >= 6.5) {
                aprovados++;
            }

            System.out.println("Calcular a média de outro aluno Sim/Não?");
            resposta = scanner.next();
        }

        System.out.println("Quantidade de alunos aprovados: " + aprovados);
        scanner.close();
    }
}
