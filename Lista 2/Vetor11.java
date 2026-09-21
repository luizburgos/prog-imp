import java.util.Scanner;

public class Vetor11 {

    public static void vetor(double[] V) {
        Scanner scanner = new Scanner(System.in);

        double soma = 0;

        for (int i = 0; i < V.length; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            V[i] = scanner.nextDouble();
            soma += V[i];
        }

        double m = soma / V.length;
        double somaQuadrados = 0;

        for (int i = 0; i < V.length; i++) {
            somaQuadrados += Math.pow(V[i] - m, 2);
        }

        double desvio = Math.sqrt(somaQuadrados / V.length);

        System.out.println("Média: " + m);
        System.out.println("Desvio padrão: " + desvio);

        scanner.close();
    }

    public static void main(String[] args) {
        double[] V = new double[10];

        vetor(V);
    }
}