import java.util.Scanner;

public class Vetor13 {

    public static void imprimeTrianguloPascal(int n) {
        int[] linhaAnterior = new int[n];
        int[] linhaAtual = new int[n];

        for (int i = 0; i < n; i++) {
            linhaAtual[0] = 1;

            for (int j = 1; j <= i; j++) {
                if (j == i) {
                    linhaAtual[j] = 1;
                } else {
                    linhaAtual[j] = linhaAnterior[j - 1] + linhaAnterior[j];
                }
            }

            for (int j = 0; j <= i; j++) {
                System.out.print(linhaAtual[j] + " ");
            }
            System.out.println();

            for (int j = 0; j <= i; j++) {
                linhaAnterior[j] = linhaAtual[j];
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro positivo n: ");
        int n = sc.nextInt();

        imprimeTrianguloPascal(n);

        sc.close();
    }
}