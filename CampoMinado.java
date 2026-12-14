import java.util.Scanner;

public class CampoMinado {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int N = entrada.nextInt();

        int[] tabuleiro = new int[N];
        int[] saida = new int[N];

        for (int i = 0; i < N; i++) {
            tabuleiro[i] = entrada.nextInt();
        }

        for (int i = 0; i < N; i++) {

            if (tabuleiro[i] == 1) {
                saida[i]++;
            }

            if (i > 0 && tabuleiro[i - 1] == 1) {
                saida[i]++;
            }

            if (i < N - 1 && tabuleiro[i + 1] == 1) {
                saida[i]++;
            }
        }

        for (int i = 0; i < N; i++) {
            System.out.println(saida[i]);
        }
    }
}
