import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sl;
        int qls;

        do {
            System.out.println("Digite o número de seções (1 a 100):");
            sl = sc.nextInt();

            if (sl < 1 || sl > 100) {
                System.out.println("Valor incorreto! Digite novamente.");
            }

        } while (sl < 1 || sl > 100);

        for (int i = 0; i < sl; i++) {
            do {
                System.out.println("Digite o número de livros da seção " + (i + 1) + " (1 a 1000):");
                qls = sc.nextInt();

                if (qls < 1 || qls > 1000) {
                    System.out.println("Valor incorreto! Digite novamente.");
                }

            } while (qls < 1 || qls > 1000);

            double v[] = new double[qls];

            for (int j = 0; j < v.length; j++) {
                v[j] = sc.nextDouble();
            }

            // Selection sort
            for (int j = 0; j < v.length - 1; j++) {
                int menor = j;
                for (int k = j + 1; k < v.length; k++) {
                    if (v[k] < v[menor]) {
                        menor = k;
                    }
                }

                double temp = v[menor];
                v[menor] = v[j];
                v[j] = temp;
            }

            // saída
            System.out.print("Precos ordenados da secao " + (i + 1) + ": ");
            for (int j = 0; j < v.length; j++) {
                System.out.printf("%.2f", v[j]);
                if (j < v.length - 1) System.out.print(" ");
            }
            System.out.println();

            System.out.printf("Preco mais barato da secao %d: %.2f%n", (i + 1), v[0]);
            System.out.printf("Preco mais caro da secao %d: %.2f%n", (i + 1), v[v.length - 1]);
        }

        sc.close();
    }
}
