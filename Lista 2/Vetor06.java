import java.util.Scanner;

public class Vetor06 {

    public static void vetor(String[] nomes, int[] idades) {
        Scanner scanner = new Scanner(System.in);

        int soma = 0;

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();

            System.out.print("Digite a idade de " + nomes[i] + ": ");
            idades[i] = scanner.nextInt();
            scanner.nextLine();

            soma += idades[i];
        }

        double media = (double) soma / idades.length;

        System.out.println("\nIdade média: " + media);

        System.out.println("Pessoas acima da média:");

        for (int i = 0; i < nomes.length; i++) {
            if (idades[i] > media) {
                System.out.println(nomes[i]);
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        String[] nomes = new String[20];
        int[] idades = new int[20];

        vetor(nomes, idades);
    }
}