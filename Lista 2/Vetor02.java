import java.util.Scanner;

public class Vetor02 {

    public static void vetor() {
        Scanner scanner = new Scanner(System.in);

        int[] A = new int[6];

        for (int i = 0; i < 6; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            A[i] = scanner.nextInt();
        }

        System.out.print("Valores lidos: [ ");

        for (int i = 0; i < 6; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.print("]");
        scanner.close();
    }
    public static void main(String[] args) {
        vetor();
    }
}