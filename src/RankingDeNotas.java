import java.util.Scanner;

public class RankingDeNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] notas = new double[5][2];
        double[] medias = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Digite as 2 notas do aluno " + (i + 1) + ":");
            for (int j = 0; j < 2; j++) {
                notas[i][j] = sc.nextDouble();
            }
            medias[i] = (notas[i][0] + notas[i][1]) / 2;
        }

        System.out.println("\nMédias dos Alunos:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Aluno " + (i + 1) + ": " + medias[i]);
        }
    }
}
