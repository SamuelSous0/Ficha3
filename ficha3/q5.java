import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();

        for (int i = 1; i <= p; i++) {
            int n = sc.nextInt();
            int[] vendas = new int[n];

            for (int j = 0; j < n; j++) {
                vendas[j] = sc.nextInt();
            }

            for (int j = 1; j < n; j++) {
                int chave = vendas[j];
                int k = j - 1;
                while (k >= 0 && vendas[k] > chave) {
                    vendas[k + 1] = vendas[k];
                    k--;
                }
                vendas[k + 1] = chave;
            }

            System.out.print("Vendas ordenadas do produto " + i + ": ");
            for (int j = 0; j < n; j++) {
                System.out.print(vendas[j]);
                if (j < n - 1) System.out.print(" ");
            }
            System.out.println();

            double mediana;
            if (n % 2 == 0) {
                mediana = (vendas[n / 2 - 1] + vendas[n / 2]) / 2.0;
            } else {
                mediana = vendas[n / 2];
            }

            System.out.println("Mediana das vendas do produto " + i + ": " + mediana);
        }
    }
}
