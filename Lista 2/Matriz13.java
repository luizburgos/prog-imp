import java.util.Scanner;

public class Matriz13 {

    public static void inicializaMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = -1;
            }
        }
    }

    public static void vendePoltrona(int[][] matriz, int fila, int poltrona) {
        if (matriz[fila][poltrona] == -1) {
            matriz[fila][poltrona] = 1;
        } else {
            System.out.println("Poltrona já foi vendida");
        }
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
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[10][10];

        inicializaMatriz(matriz);

        System.out.print("Número de tentativas de compras: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Fila: ");
            int fila = sc.nextInt();
            System.out.print("Poltrona: ");
            int poltrona = sc.nextInt();

            vendePoltrona(matriz, fila, poltrona);
        }

        System.out.println("Matriz final:");
        imprimeMatriz(matriz);

        sc.close();
    }
}