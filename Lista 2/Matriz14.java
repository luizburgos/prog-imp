import java.util.Scanner;

public class Matriz14 {

    public static void leFaltas(String[] nomes, char[][] presencas, Scanner sc) {
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome do aluno: ");
            nomes[i] = sc.next();

            System.out.print("Presença nos 30 dias (P/F): ");
            for (int j = 0; j < 30; j++) {
                presencas[i][j] = sc.next().charAt(0);
            }
        }
    }

    public static int contaFaltas(char[] presencaAluno) {
        int faltas = 0;
        for (int j = 0; j < presencaAluno.length; j++) {
            if (presencaAluno[j] == 'F') {
                faltas++;
            }
        }
        return faltas;
    }

    public static void imprimeReprovados(String[] nomes, char[][] presencas) {
        for (int i = 0; i < nomes.length; i++) {
            int faltas = contaFaltas(presencas[i]);

            if (faltas > 10) {
                System.out.print(nomes[i] + " - dias: ");
                for (int j = 0; j < presencas[i].length; j++) {
                    if (presencas[i][j] == 'F') {
                        System.out.print((j + 1) + " ");
                    }
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número de alunos: ");
        int n = sc.nextInt();

        String[] nomes = new String[n];
        char[][] presencas = new char[n][30];

        leFaltas(nomes, presencas, sc);
        imprimeReprovados(nomes, presencas);

        sc.close();
    }
}