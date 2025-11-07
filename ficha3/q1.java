import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int X = entrada.nextInt();

        int N = entrada.nextInt();

        int[] vetor = new int[N];

        for (int i = 0; i < N; i++) {
            vetor[i] = entrada.nextInt();
        }

        boolean encontrado = false;

        for (int i = 0; i < N; i++) {
            if (vetor[i] == X) {
                System.out.println(i);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("-1");
        }

        entrada.close();
    }
}
