import java.util.Scanner;

public class Matriz12 {

    public static double[][] somaMatrizes(double[][] a, double[][] b) {
        double[][] resultado = new double[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                resultado[i][j] = a[i][j] + b[i][j];
            }
        }
        return resultado;
    }

    public static double[][] subtraiMatrizes(double[][] a, double[][] b) {
        double[][] resultado = new double[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                resultado[i][j] = b[i][j] - a[i][j];
            }
        }
        return resultado;
    }

    public static void somaConstante(double[][] a, double[][] b, double constante) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] += constante;
                b[i][j] += constante;
            }
        }
    }

    public static void imprimeMatriz(double[][] matriz, String nome) {
        System.out.println(nome + ":");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%.2f ", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] matrizA = new double[2][2];
        double[][] matrizB = new double[2][2];

        System.out.println("Digite os valores da matriz A:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                matrizA[i][j] = sc.nextDouble();
            }
        }

        System.out.println("Digite os valores da matriz B:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                matrizB[i][j] = sc.nextDouble();
            }
        }

        int opcao;

        do {
            System.out.println();
            System.out.println("Menu:");
            System.out.println("a. Somar as duas matrizes");
            System.out.println("b. Subtrair a primeira matriz da segunda");
            System.out.println("c. Adicionar uma constante às duas matrizes");
            System.out.println("d. Imprimir as matrizes");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            String escolha = sc.next();

            switch (escolha) {
                case "a":
                    double[][] soma = somaMatrizes(matrizA, matrizB);
                    imprimeMatriz(soma, "Matriz resultante da soma");
                    break;

                case "b":
                    double[][] subtracao = subtraiMatrizes(matrizA, matrizB);
                    imprimeMatriz(subtracao, "Matriz resultante da subtração");
                    break;

                case "c":
                    System.out.print("Digite a constante: ");
                    double constante = sc.nextDouble();
                    somaConstante(matrizA, matrizB, constante);
                    System.out.println("Constante adicionada às matrizes A e B.");
                    break;

                case "d":
                    imprimeMatriz(matrizA, "Matriz A");
                    imprimeMatriz(matrizB, "Matriz B");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.print("Deseja continuar? (s/n): ");
            opcao = sc.next().equalsIgnoreCase("s") ? 1 : 0;

        } while (opcao == 1);

        sc.close();
    }
}