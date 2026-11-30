import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o custo de fábrica do carro:");
        double custoFabrica = scanner.nextDouble();

        double distribuidor = custoFabrica * 0.28;
        double impostos = custoFabrica * 0.45;
        double custoFinal = custoFabrica + distribuidor + impostos;

        System.out.println("Custo final ao consumidor: R$ " + custoFinal);
        scanner.close();
    }
}
