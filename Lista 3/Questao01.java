import java.util.Scanner;

public class Questao01 {

    static void insertionSort(int[] v) {
        for (int i = 1; i < v.length; i++) {
            int chave = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > chave) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = chave;
        }
    }

    static double mediana(int[] v) {
        int n = v.length;
        if (n % 2 == 1) {
            return v[n / 2];
        }
        return (v[n / 2 - 1] + v[n / 2]) / 2.0;
    }

    static int[] lerVetor(Scanner sc, int n) {
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = sc.nextInt();
        }
        return v;
    }

    static void exibirProduto(int numero, int[] v) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < v.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(v[i]);
        }
        System.out.println("Vendas ordenadas do produto " + numero + ": " + sb);
        System.out.println("Mediana das vendas do produto " + numero + ": " + mediana(v));
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        for (int i = 1; i <= p; i++) {
            int n = sc.nextInt();
            int[] vendas = lerVetor(sc, n);
            insertionSort(vendas);
            exibirProduto(i, vendas);
        }
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}