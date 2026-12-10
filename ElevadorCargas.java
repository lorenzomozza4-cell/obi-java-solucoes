import java.util.Scanner;

public class ElevadorCargas {
    public static void main(String [] args) {
        Scanner entrada = new Scanner(System.in);

        int A = entrada.nextInt();
        int B = entrada.nextInt();
        int C = entrada.nextInt();

        boolean S = false;
        boolean N = false;

        if ((A > 300 || B > 300 || C > 300) || ((A + B + C) > 500)) {
            N = true;
        }
        else {
            S = true;
        }

        if (S) {
            System.out.println("S");
        }
        else {
            System.out.println("N");
        }
    }

}
