public class Exercicio22 {
    public static void main(String[] args) {
        int contador = 1;
        for (int i = 1; i <= 20; i++) {
            System.out.print("(" + i + ", ");
            for (int j = 1; j <= 10; j++) {
                System.out.print(contador);
                if (j < 10) {
                    System.out.print(", ");
                }
                contador++;
            }
            System.out.println(")");
        }
    }
}
