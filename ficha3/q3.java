import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       int n = sc.nextInt();
       int busca = sc.nextInt();
       int contador = 0;

//       int[] m = new int[n];

        int[] m = {
                4, 9, 14, 14, 21, 24, 27, 30, 34, 37,
                42, 44, 52, 52, 54, 56, 57, 64, 65, 66,
                71, 81, 83, 84, 85, 85, 89, 96, 97, 98
        };


//        for (int i = 0; i < n; i++) {
//           m[i] = sc.nextInt();
//       }

       int ini = 0;
       int fim = n - 1;
       boolean encontrado = false;

       while (ini <= fim) {
           int meio = (ini + fim) / 2;
           contador++;

           if (m[meio] == busca) {
               System.out.println(meio);
               System.out.println(contador);
               encontrado = true;
               break;
           } else if (m[meio] < busca) {
               ini = meio + 1;
           } else {
               fim = meio - 1;
           }
       }
       if (!encontrado) {
           System.out.println("-1 " + contador);
       }
    }
}
