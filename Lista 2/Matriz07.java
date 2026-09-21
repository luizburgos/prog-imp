import java.util.Scanner;

public class Matriz07 {

    public static int somaAcima(int[][] matriz) {
        int soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (j > i) {
                    soma += matriz[i][j];
                }
            }
        }
        return soma;
    }

    public static int somaAbaixo(int[][] matriz) {
        int soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (j < i) {
                    soma += matriz[i][j];
                }
            }
        }
        return soma;
    }

    public static int somaDiagonalPrincipal(int[][] matriz) {
        int soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            soma += matriz[i][i];
        }
        return soma;
    }

    public static int somaDiagonalSecundaria(int[][] matriz) {
        int soma = 0;
        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            soma += matriz[i][n - 1 - i];
        }
        return soma;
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

        System.out.println("Soma acima da diagonal principal: " + somaAcima(matriz));
        System.out.println("Soma abaixo da diagonal principal: " + somaAbaixo(matriz));
        System.out.println("Soma da diagonal principal: " + somaDiagonalPrincipal(matriz));
        System.out.println("Soma da diagonal secundária: " + somaDiagonalSecundaria(matriz));

        sc.close();
    }
}