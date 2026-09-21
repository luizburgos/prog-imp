public class Vetor09 {

    public static void vetor(int[] A) {
        int numero = 0;
        int posicao = 0;

        while (posicao < A.length) {

            if (numero % 7 != 0 || numero % 10 == 7) {
                A[posicao] = numero;
                posicao++;
            }

            numero++;
        }

        System.out.println("Vetor:");

        for (int i = 0; i < A.length; i++) {
            System.out.println(A[i]);
        }
    }

    public static void main(String[] args) {
        int[] A = new int[100];

        vetor(A);
    }
}