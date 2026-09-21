import java.util.Random;

public class Matriz08 {

    public static void geraMatriz(int[][] matriz) {
        Random r = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = r.nextInt(20) + 1;
            }
        }
    }

    public static int[][] transformaTriangularInferior(int[][] matriz) {
        int n = matriz.length;
        int[][] resultado = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j > i) {
                    resultado[i][j] = 0;
                } else {
                    resultado[i][j] = matriz[i][j];
                }
            }
        }

        return resultado;
    }

    public static void imprimeMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matriz = new int[4][4];

        geraMatriz(matriz);

        System.out.println("Matriz original:");
        imprimeMatriz(matriz);

        int[][] triangular = transformaTriangularInferior(matriz);

        System.out.println("Matriz triangular inferior:");
        imprimeMatriz(triangular);
    }
}