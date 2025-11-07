import java.util.Scanner;

public class q4 {

    public static String buscarTitulo(String[][] matriz, String[] generos, String busca) {
        for (int i = 0; i < matriz.length; i++) {
            int inicio = 0;
            int fim = matriz[i].length - 1;

            while (inicio <= fim) {
                int meio = (inicio + fim) / 2;
                int comp = busca.compareToIgnoreCase(matriz[i][meio]);

                if (comp == 0) {
                    return generos[i];
                } else if (comp < 0) {
                    fim = meio - 1;
                } else {
                    inicio = meio + 1;
                }
            }
        }
        return "Nao encontrado";
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int l = s.nextInt();
        int c = s.nextInt();
        s.nextLine();

        String[] generos = new String[l];
        for (int i = 0; i < l; i++) {
            generos[i] = s.nextLine();
        }

        String[][] matriz = new String[l][c];
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = s.nextLine();
            }
        }

        String busca = s.nextLine();

        String resultado = buscarTitulo(matriz, generos, busca);
        System.out.println(resultado);

        s.close();
    }
}
