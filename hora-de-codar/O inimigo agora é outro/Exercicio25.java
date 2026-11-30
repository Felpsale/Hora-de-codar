import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] itens = new String[12];

        for (int i = 0; i < 12; i++) {
            System.out.println("Informe o " + (i + 1) + "º elemento:");
            itens[i] = scanner.next();
        }

        System.out.print("Saída 1: ");
        for (int i = 11; i >= 0; i--) {
            System.out.print(itens[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        String[] numeros = new String[12];
        String[] letras = new String[12];
        int qtdNumeros = 0;
        int qtdLetras = 0;

        for (int i = 11; i >= 0; i--) {
            char c = itens[i].charAt(0);
            if (c >= '0' && c <= '9') {
                numeros[qtdNumeros] = itens[i];
                qtdNumeros++;
            } else {
                letras[qtdLetras] = itens[i];
                qtdLetras++;
            }
        }

        System.out.print("Saída 2: ");
        for (int i = 0; i < qtdNumeros; i++) {
            System.out.print(numeros[i]);
            if (i < qtdNumeros - 1) {
                System.out.print(", ");
            }
        }
        System.out.print(" - ");
        for (int i = 0; i < qtdLetras; i++) {
            System.out.print(letras[i]);
            if (i < qtdLetras - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        scanner.close();
    }
}
