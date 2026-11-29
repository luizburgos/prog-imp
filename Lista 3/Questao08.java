import java.util.Scanner;

public class Questao08 {

    static int somaInteiros(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + somaInteiros(n - 1);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite N (positivo): ");
        int n = sc.nextInt();
        System.out.println("Soma = " + somaInteiros(n));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}