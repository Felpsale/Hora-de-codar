import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double salarioFixo = 5000.00;

        System.out.println("Informe o número de carros vendidos:");
        int carrosVendidos = scanner.nextInt();
        System.out.println("Informe a comissão fixa por carro vendido:");
        double comissaoFixa = scanner.nextDouble();

        double[] vendas = new double[carrosVendidos];
        double valorTotalVendas = 0;

        for (int i = 0; i < carrosVendidos; i++) {
            System.out.println("Informe o valor da " + (i + 1) + "ª venda:");
            vendas[i] = scanner.nextDouble();
            valorTotalVendas = valorTotalVendas + vendas[i];
        }

        double totalComissaoFixa = carrosVendidos * comissaoFixa;
        double bonusPercentual = valorTotalVendas * 0.05;
        double salarioFinal = salarioFixo + totalComissaoFixa + bonusPercentual;

        System.out.println("Salário fixo: R$ " + salarioFixo);
        for (int i = 0; i < carrosVendidos; i++) {
            System.out.println("Venda " + (i + 1) + ": R$ " + vendas[i] + " | Comissão fixa: R$ " + comissaoFixa + " | 5% da venda: R$ " + (vendas[i] * 0.05));
        }
        System.out.println("Total comissão fixa: R$ " + totalComissaoFixa);
        System.out.println("Total percentual (5%): R$ " + bonusPercentual);
        System.out.println("Salário final: R$ " + salarioFinal);
        scanner.close();
    }
}
