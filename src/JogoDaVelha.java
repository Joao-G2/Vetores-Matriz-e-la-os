import java.util.Scanner;

public class JogoDaVelha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tabuleiro = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = '-';
            }
        }

        for (int rodada = 0; rodada < 2; rodada++) {
            System.out.print("Jogador " + (rodada % 2 == 0 ? "X" : "O") + " - Digite linha e coluna (0 a 2): ");
            int linha = sc.nextInt();
            int coluna = sc.nextInt();

            if (tabuleiro[linha][coluna] == '-') {
                tabuleiro[linha][coluna] = (rodada % 2 == 0 ? 'X' : 'O');
            } else {
                System.out.println("Posição já ocupada!");
                rodada--;
            }

            System.out.println("Tabuleiro:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(tabuleiro[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
