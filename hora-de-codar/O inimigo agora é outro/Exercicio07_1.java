import java.util.Scanner;

public class Exercicio07_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double maior1 = 0;
        double maior2 = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Informe o " + i + "º valor:");
            double valor = scanner.nextDouble();

            if (i == 1) {
                maior1 = valor;
            } else if (i == 2) {
                if (valor > maior1) {
                    maior2 = maior1;
                    maior1 = valor;
                } else {
                    maior2 = valor;
                }
            } else {
                if (valor > maior1) {
                    maior2 = maior1;
                    maior1 = valor;
                } else if (valor > maior2) {
                    maior2 = valor;
                }
            }
        }

        System.out.println("Soma dos dois maiores: " + (maior1 + maior2));
        scanner.close();
    }
}
