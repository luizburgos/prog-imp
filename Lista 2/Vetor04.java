import java.util.Scanner;

public class Vetor04 {

    public static void vetor(String[] A) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < A.length; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            A[i] = scanner.nextLine();
        }

        System.out.println("\nNomes na ordem contrária:");

        for (int i = A.length - 1; i >= 0; i--) {
            System.out.println(A[i]);
        }

        scanner.close();
    }

    public static void main(String[] args) {
        String[] A = new String[15];
        vetor(A);
    }
}