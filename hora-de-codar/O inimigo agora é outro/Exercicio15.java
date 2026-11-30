public class Exercicio15 {
    public static void main(String[] args) {
        int anacleto = 150;
        int felisberto = 110;
        int anos = 0;

        while (felisberto <= anacleto) {
            anacleto = anacleto + 2;
            felisberto = felisberto + 3;
            anos++;
        }

        System.out.println("Anos necessários: " + anos);
    }
}
