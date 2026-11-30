import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o número de horas trabalhadas no mês:");
        double horasTrabalhadas = scanner.nextDouble();
        System.out.println("Informe o salário por hora:");
        double salarioHora = scanner.nextDouble();

        double salarioTotal;
        if (horasTrabalhadas > 160) {
            double horasExtras = horasTrabalhadas - 160;
            salarioTotal = (160 * salarioHora) + (horasExtras * salarioHora * 1.5);
        } else {
            salarioTotal = horasTrabalhadas * salarioHora;
        }

        System.out.println("Salário total: R$ " + salarioTotal);
        scanner.close();
    }
}
