import java.util.Scanner;

public class Questao03 {

    static void bubbleSortDecrescente(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] < v[j + 1]) {
                    int aux = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = aux;
                    trocou = true;
                }
            }
            if (!trocou) break;
        }
    }

    static int[] lerAvaliacoes(Scanner sc, int n) {
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = sc.nextInt();
        }
        return v;
    }

    static void exibir(int[] v) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < v.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(v[i]);
        }
        System.out.println("Avaliacoes ordenadas: " + sb);
        System.out.println("Melhor avaliacao: " + v[0]);           
        System.out.println("Pior avaliacao: " + v[v.length - 1]);    
    }

    static void executar() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] avaliacoes = lerAvaliacoes(sc, n);
        bubbleSortDecrescente(avaliacoes);
        exibir(avaliacoes);
        sc.close();
    }

    public static void main(String[] args) {
        executar();
    }
}