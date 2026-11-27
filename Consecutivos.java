import java.util.Scanner;

public class Consecutivos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int N = entrada.nextInt();

        int[] numeros = new int[N];

        for (int i = 0; i < N; i++) {
            numeros[i] = entrada.nextInt();
        }

        int maiorContagem = 1;
        int contador = 1;

        for (int i = 0; i < N - 1; i++) {
            if (numeros[i] == numeros[i + 1]) {
                contador++;

                if (contador > maiorContagem) {
                    maiorContagem = contador;
                }
            }
            else {
                contador = 1;
            }
        }

        System.out.println(maiorContagem);

        }
    }

