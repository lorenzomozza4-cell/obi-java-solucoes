import java.util.Scanner;

public class RecordeSaltoDistancia {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        int N = entrada.nextInt();
        int salto = 0;
        int recorde = 0;
        int numeroRecordesFinais = 0;



        for (int i = 0; i < N; i++) {
            salto = entrada.nextInt();

            if (i == 0) {
                recorde = salto;
            }
            else if (salto > recorde) {
                recorde = salto;
                numeroRecordesFinais++;
            }

        }

        System.out.println(numeroRecordesFinais);


    }
}
