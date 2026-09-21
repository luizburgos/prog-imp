import java.util.Scanner;

public class Vetor12 {

    public static void vetor(int[] A) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < A.length; i++) {
            boolean repetido;

            do {
                repetido = false;

                System.out.print("Digite o valor " + (i + 1) + ": ");
                int numero = scanner.nextInt();

                for (int j = 0; j < i; j++) {
                    if (A[j] == numero) {
                        repetido = true;
                        break;
                    }
                }

                if (repetido) {
                    System.out.println("Esse número já foi digitado. Digite outro.");
                } else {
                    A[i] = numero;
                }

            } while (repetido);
        }

        System.out.print("\nVetor final: [ ");

        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.print("]");

        scanner.close();
    }

    public static void main(String[] args) {
        int[] A = new int[10];

        vetor(A);
    }
}