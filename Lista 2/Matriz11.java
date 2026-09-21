import java.util.Scanner;

public class Matriz11 {

    public static void leMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.println("Aluno " + (i + 1) + ":");

            System.out.print("Número de matrícula: ");
            matriz[i][0] = sc.nextInt();

            System.out.print("Média das provas: ");
            matriz[i][1] = sc.nextInt();

            System.out.print("Média dos trabalhos: ");
            matriz[i][2] = sc.nextInt();
        }
    }

    public static void calculaNotaFinal(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            matriz[i][3] = matriz[i][1] + matriz[i][2];
        }
    }

    public static int matriculaMaiorNota(int[][] matriz) {
        int linhaMaior = 0;

        for (int i = 1; i < matriz.length; i++) {
            if (matriz[i][3] > matriz[linhaMaior][3]) {
                linhaMaior = i;
            }
        }

        return matriz[linhaMaior][0];
    }

    public static double mediaNotasFinais(int[][] matriz) {
        int soma = 0;

        for (int i = 0; i < matriz.length; i++) {
            soma += matriz[i][3];
        }

        return (double) soma / matriz.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][4];

        leMatriz(matriz, sc);
        calculaNotaFinal(matriz);

        System.out.println("Matrícula do aluno com maior nota final: " + matriculaMaiorNota(matriz));
        System.out.println("Média aritmética das notas finais: " + mediaNotasFinais(matriz));

        sc.close();
    }
}