import java.util.Scanner;

public class Vetor10 {

    public static void vetor(int[] x, int[] y) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os valores do vetor X:");

        for (int i = 0; i < x.length; i++) {
            System.out.print("X[" + i + "]: ");
            x[i] = scanner.nextInt();
        }

        System.out.println("\nDigite os valores do vetor Y:");

        for (int i = 0; i < y.length; i++) {
            System.out.print("Y[" + i + "]: ");
            y[i] = scanner.nextInt();
        }

        System.out.print("\nSoma: [ ");

        for (int i = 0; i < x.length; i++) {
            System.out.print((x[i] + y[i]) + " ");
        }

        System.out.print("]");

        System.out.print("\nProduto: [ ");

        for (int i = 0; i < x.length; i++) {
            System.out.print((x[i] * y[i]) + " ");
        }

        System.out.print("]");

        System.out.print("\nDiferença (X - Y): [ ");

        for (int i = 0; i < x.length; i++) {
            boolean existe = false;

            for (int j = 0; j < y.length; j++) {
                if (x[i] == y[j]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                System.out.print(x[i] + " ");
            }
        }

        System.out.print("]");

        System.out.print("\nInterseção: [ ");

        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < y.length; j++) {
                if (x[i] == y[j]) {
                    System.out.print(x[i] + " ");
                    break;
                }
            }
        }

        System.out.print("]");

        System.out.print("\nUnião: [ ");

        for (int i = 0; i < x.length; i++) {
            System.out.print(x[i] + " ");
        }

        for (int i = 0; i < y.length; i++) {
            boolean existe = false;

            for (int j = 0; j < x.length; j++) {
                if (y[i] == x[j]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                System.out.print(y[i] + " ");
            }
        }

        System.out.print("]");

        scanner.close();
    }

    public static void main(String[] args) {
        int[] x = new int[5];
        int[] y = new int[5];

        vetor(x, y);
    }
}