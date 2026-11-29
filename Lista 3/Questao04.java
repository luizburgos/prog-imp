import java.util.Scanner;

public class Questao04 {

    static long fatorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * fatorial(n - 1);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite n: ");
        int n = sc.nextInt();
        System.out.println(fatorial(n));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}