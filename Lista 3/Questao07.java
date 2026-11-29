import java.util.Scanner;

public class Questao07 {

    static boolean ehPrimo(int n, int divisor) {
        if (n < 2) {
            return false;
        }
        if (divisor * divisor > n) { 
            return true;
        }
        if (n % divisor == 0) {
            return false;
        }
        return ehPrimo(n, divisor + 1);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero inteiro: ");
        int n = sc.nextInt();
        if (ehPrimo(n, 2)) {
            System.out.println(n + " e primo");
        } else {
            System.out.println(n + " nao e primo");
        }
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}