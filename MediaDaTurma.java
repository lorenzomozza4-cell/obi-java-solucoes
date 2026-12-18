import java.util.Locale;
import java.util.Scanner;

public class MediaDaTurma {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);

        int N = entrada.nextInt();
        double [] notas = new double[N];
        double mediaTurma = 0.0;
        int contadorFinal = 0;

        for (int i = 0; i < N; i++) {
            notas[i] = entrada.nextDouble();
            mediaTurma += notas[i];
        }

        mediaTurma = mediaTurma / N;

        for (int i = 0; i < N; i++) {
            if (notas[i] > mediaTurma) {
                contadorFinal++;
            }
        }

        System.out.println(contadorFinal);
    }
}
