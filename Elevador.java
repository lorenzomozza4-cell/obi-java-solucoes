import java.util.Scanner;

public class Elevador {

    public static void main (String[] args) {
        Scanner entrada = new Scanner(System.in);

        int N = entrada.nextInt();
        int C = entrada.nextInt();

        int totalPessoas = 0;
        boolean exedeu = false;

        for (int i = 0;i < N; i++) {
            int S = entrada.nextInt();
            int E = entrada.nextInt(); 
            totalPessoas += E - S;

            if (totalPessoas > C) {
                exedeu = true;
            }
        }

        if (exedeu == true){
            System.out.println("S");
        }
        else {
            System.out.println("N");
        }
    }
}
