import java.util.Scanner;

public class Matriz10 {

    public static int[] somaColunas(int[][] matriz) {
        int[] vetor = new int[matriz[0].length];

        for (int j = 0; j < matriz[0].length; j++) {
            int soma = 0;
            for (int i = 0; i < matriz.length; i++) {
                soma += matriz[i][j];
            }
            vetor[j] = soma;
        }

        return vetor;
    }

    public static void imprimeVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        int[] vetor = somaColunas(matriz);

        System.out.println("Vetor com a soma das colunas:");
        imprimeVetor(vetor);

        sc.close();
    }
}