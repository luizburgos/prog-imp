import java.util.Scanner;

public class Vetor08 {

    public static void vetor(int[] A, int[] B, int[] C) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os valores do vetor A:");

        for (int i = 0; i < A.length; i++) {
            System.out.print("A[" + i + "]: ");
            A[i] = scanner.nextInt();
        }

        System.out.println("\nDigite os valores do vetor B:");

        for (int i = 0; i < B.length; i++) {
            System.out.print("B[" + i + "]: ");
            B[i] = scanner.nextInt();
        }

        for (int i = 0; i < C.length; i++) {
            if (i % 2 == 0) {
                C[i] = A[i];
            } else {
                C[i] = B[i];
            }
        }

        System.out.print("\nVetor C: [ ");

        for (int i = 0; i < C.length; i++) {
            System.out.print(C[i] + " ");
        }

        System.out.print("]");

        scanner.close();
    }

    public static void main(String[] args) {
        int[] A = new int[10];
        int[] B = new int[10];
        int[] C = new int[10];

        vetor(A, B, C);
    }
}