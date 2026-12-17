import java.util.Scanner;

public class CompararUltimoNumeroComRestoDaSequencia {
    public static void main (String[] args) {
        Scanner entrada = new Scanner (System.in);

        int N = entrada.nextInt();
        int[] senha = new int[N];
        int ultimo = 0;

        for (int i = 0; i < N; i++) {
            senha[i] = entrada.nextInt();
        }
        ultimo = senha[N -1];

        for (int i = N - 1; i >= 0; i--) {
            if (senha[i] > ultimo) {
                System.out.println(senha[i]);
            }
        }
    }
}
