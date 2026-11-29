import java.util.Scanner;

public class Questao12 {

    static long pell(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return 2 * pell(n - 1) + pell(n - 2);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite N: ");
        int n = sc.nextInt();
        System.out.println("Pell(" + n + ") = " + pell(n));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}