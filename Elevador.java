import java.util.Scanner;

public class Elevador {

    public static void main (String[] args) {
        Scanner entrada = new Scanner(System.in);

        int N = entrada.nextInt(); //N = Número de leituras realizadas pelo sensor
        int C = entrada.nextInt(); //C = capacidade máxima

        int totalPessoas = 0;
        boolean exedeu = false;

        for (int i = 0;i < N; i++) {
            int S = entrada.nextInt(); //S = Quantas pessoas saíram
            int E = entrada.nextInt(); //E = Quantas pessoas entraram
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