import java.util.Scanner;

public class Questao06 {

    static int potencia(int x, int n) {
        if (n == 0) {
            return 1;
        }
        return x * potencia(x, n - 1);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base x: ");
        int x = sc.nextInt();
        System.out.print("Digite o expoente n (>= 0): ");
        int n = sc.nextInt();
        System.out.println(x + "^" + n + " = " + potencia(x, n));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}