import java.util.Scanner;

public class CacadorPares {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        int N = entrada.nextInt();

        int[] numeros = new int[N];

        for (int i = 0; i < N; i++) {
            numeros[i] = entrada.nextInt();
        }

        for (int i = 0; i < N; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }

    }
}
