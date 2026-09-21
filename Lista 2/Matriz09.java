import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Matriz09 {

    public static void geraCartela(int[][] cartela) {
        Random r = new Random();
        Set<Integer> usados = new HashSet<>();

        for (int i = 0; i < cartela.length; i++) {
            for (int j = 0; j < cartela[i].length; j++) {
                int numero;
                do {
                    numero = r.nextInt(100);
                } while (usados.contains(numero));

                usados.add(numero);
                cartela[i][j] = numero;
            }
        }
    }

    public static void imprimeCartela(int[][] cartela) {
        for (int i = 0; i < cartela.length; i++) {
            for (int j = 0; j < cartela[i].length; j++) {
                System.out.printf("%3d ", cartela[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] cartela = new int[5][5];

        geraCartela(cartela);
        imprimeCartela(cartela);
    }
}