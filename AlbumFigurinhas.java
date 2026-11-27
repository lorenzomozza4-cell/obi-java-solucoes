import java.util.Scanner;

public class AlbumFigurinhas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int N = entrada.nextInt(); //Núemro total de figurinhas
        boolean[] album = new boolean[N + 1];

        int M = entrada.nextInt(); //Número de figurinhas já compradas

        for (int i = 0; i < M; i++) {
            int fig = entrada.nextInt();
            album[fig] = true;
        }

        int faltam = 0;
        for (int i = 1; i <= N; i++) {
            if (album[i] == false) {
                faltam++;
            }
        }
        System.out.println(faltam);
    }
}
