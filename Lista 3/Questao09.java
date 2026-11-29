import java.util.Scanner;

public class Questao09 {

    static double somaInversos(int n) {
        if (n <= 0) {
            return 0;
        }
        return 1.0 / n + somaInversos(n - 1);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite N (positivo): ");
        int n = sc.nextInt();
        System.out.println("Soma = " + somaInversos(n));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}