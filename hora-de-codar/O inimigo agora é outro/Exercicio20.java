import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o nome do produto:");
        String produto = scanner.nextLine();
        System.out.println("Informe a quantidade adquirida:");
        int quantidade = scanner.nextInt();
        System.out.println("Informe o preço unitário:");
        double precoUnitario = scanner.nextDouble();

        double valorVenda = quantidade * precoUnitario;
        double percentualDesconto;

        if (quantidade <= 5) {
            percentualDesconto = 2;
        } else if (quantidade <= 10) {
            percentualDesconto = 3;
        } else {
            percentualDesconto = 5;
        }

        double valorDesconto = valorVenda * (percentualDesconto / 100);
        double valorImposto = valorVenda * 0.20;
        double totalPagar = valorVenda - valorDesconto;

        System.out.println("===== NOTA FISCAL =====");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitário: R$ " + precoUnitario);
        System.out.println("Valor da venda: R$ " + valorVenda);
        System.out.println("Desconto (" + percentualDesconto + "%): R$ " + valorDesconto);
        System.out.println("Imposto fixo (20%): R$ " + valorImposto);
        System.out.println("Total a pagar: R$ " + totalPagar);
        scanner.close();
    }
}
