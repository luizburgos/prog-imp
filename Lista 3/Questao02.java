import java.util.Locale;
import java.util.Scanner;

public class Questao02 {

    static void selectionSort(double[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[menor]) {
                    menor = j;
                }
            }
            double aux = v[i];
            v[i] = v[menor];
            v[menor] = aux;
        }
    }

    static double[] lerPrecos(Scanner sc, int n) {
        double[] v = new double[n];
        for (int i = 0; i < n; i++) {
            v[i] = sc.nextDouble();
        }
        return v;
    }

    static String formatar(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }

    static void exibirSecao(int numero, double[] v) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < v.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(formatar(v[i]));
        }
        System.out.println("Precos ordenados da secao " + numero + ": " + sb);
        System.out.println("Preco mais barato da secao " + numero + ": " + formatar(v[0]));
        System.out.println("Preco mais caro da secao " + numero + ": " + formatar(v[v.length - 1]));
    }

    static void executar() {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int s = sc.nextInt();
        for (int i = 1; i <= s; i++) {
            int n = sc.nextInt();
            double[] precos = lerPrecos(sc, n);
            selectionSort(precos);
            exibirSecao(i, precos);
        }
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}