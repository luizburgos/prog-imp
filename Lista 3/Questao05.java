import java.util.Scanner;

public class Questao05 {

    static String decimalParaBinario(int n) {
        if (n < 0) {
            return "-" + decimalParaBinario(-n);
        }
        if (n < 2) {
            return String.valueOf(n);
        }
        return decimalParaBinario(n / 2) + (n % 2);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero inteiro: ");
        int n = sc.nextInt();
        System.out.println(decimalParaBinario(n));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}