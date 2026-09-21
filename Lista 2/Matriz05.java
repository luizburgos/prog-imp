import java.util.Scanner;

public class Matriz05 {

    public static void imprimeMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[] buscaValor(int[][] matriz, int x) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == x) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Digite o valor [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        imprimeMatriz(matriz);

        System.out.print("Digite o valor X a ser buscado: ");
        int x = sc.nextInt();

        int[] posicao = buscaValor(matriz, x);

        if (posicao != null) {
            System.out.println("Valor encontrado na linha " + posicao[0] + " e coluna " + posicao[1]);
        } else {
            System.out.println("Não encontrado");
        }

        sc.close();
    }
}