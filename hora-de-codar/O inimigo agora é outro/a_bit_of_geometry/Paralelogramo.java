import java.util.Scanner;

public class Paralelogramo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe a base do paralelogramo:");
        double base = scanner.nextDouble();
        System.out.println("Informe a altura do paralelogramo:");
        double altura = scanner.nextDouble();
        double area = base * altura;
        System.out.println("Área do paralelogramo: " + area);
        scanner.close();
    }
}
