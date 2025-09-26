import java.util.Random;
import java.util.Scanner;

public class batalhaNavalSimples {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        char[][] mar = new char[7][7];
        boolean[][] navios = new boolean[7][7];

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                mar[i][j] = '~';
                navios[i][j] = false;
            }
        }

        int colocados = 0;
        while (colocados < 3) {
            int linha = rand.nextInt(7);
            int coluna = rand.nextInt(7);
            if (!navios[linha][coluna]) {
                navios[linha][coluna] = true;
                colocados++;
            }
        }

        int encontrados = 0;
        while (encontrados < 3) {
            System.out.print("Digite linha e coluna (0 a 6): ");
            int l = sc.nextInt();
            int c = sc.nextInt();

            if (navios[l][c]) {
                System.out.println("💥 Acertou um navio!");
                mar[l][c] = 'X';
                navios[l][c] = false;
                encontrados++;
            } else {
                System.out.println("🌊 Água...");
                mar[l][c] = 'O';
            }

            System.out.println("\nTabuleiro:");
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    System.out.print(mar[i][j] + " ");
                }
                System.out.println();
            }
        }

        System.out.println("🏆 Todos os navios foram encontrados!");

    }
}