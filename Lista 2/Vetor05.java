import java.util.Scanner;

public class Vetor05 {

    public static void vetor(int[] A) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < A.length; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            A[i] = scanner.nextInt();
        }

        System.out.print("\nElementos ímpares: [ ");

        for (int i = 0; i < A.length; i++) {
            if (A[i] % 2 != 0) {
                System.out.print(A[i] + " ");
            }
        }

        for (int i = 0; i < A.length; i++) {
            if (i % 2 == 0) {
                System.out.print(A[i] + " ");
            }
        }

        System.out.print("]");

        scanner.close();
    }

    public static void main(String[] args) {
        int[] A = new int[20];
        vetor(A);
    }
}