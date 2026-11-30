import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o número total de eleitores:");
        int totalEleitores = scanner.nextInt();
        System.out.println("Informe o percentual de votos brancos:");
        double percBrancos = scanner.nextDouble();
        System.out.println("Informe o percentual de votos válidos:");
        double percValidos = scanner.nextDouble();
        System.out.println("Informe o percentual de votos nulos:");
        double percNulos = scanner.nextDouble();

        double votosBrancos = (totalEleitores * percBrancos) / 100;
        double votosValidos = (totalEleitores * percValidos) / 100;
        double votosNulos = (totalEleitores * percNulos) / 100;

        System.out.println("Votos brancos: " + votosBrancos);
        System.out.println("Votos válidos: " + votosValidos);
        System.out.println("Votos nulos: " + votosNulos);
        scanner.close();
    }
}
