import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantidade de livros:");
        int n = sc.nextInt();
        sc.nextLine();

        String listaLivros[] = new String[n];

        System.out.println("Digite os livros:");
        for (int i = 0; i < n; i++) {
            listaLivros[i] = sc.nextLine().toLowerCase();
        }

        System.out.println("Digite palavra-chave:");
        String palavraChave = sc.nextLine().toLowerCase();

        boolean encontrado = false;

        System.out.println("Livros encontrados:");
        for (String livro : listaLivros) {
            if (livro.contains(palavraChave)) {
                System.out.println(livro);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Livro nao encontrado");
        }
    }
}
