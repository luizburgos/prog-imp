import java.util.Scanner;

public class Questao10 {

    static long potencia(int x, int k) {
        if (k == 0) {
            return 1;
        }
        return x * potencia(x, k - 1);
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite x: ");
        int x = sc.nextInt();
        System.out.print("Digite k (>= 0): ");
        int k = sc.nextInt();
        System.out.println(x + "^" + k + " = " + potencia(x, k));
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}