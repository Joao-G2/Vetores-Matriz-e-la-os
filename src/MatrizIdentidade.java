public class MatrizIdentidade {

    public static void main(String[] args) {
        int[][] identidade = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == j) {
                    identidade[i][j] = 1;
                } else {
                    identidade[i][j] = 0;
                }
            }
        }

        System.out.println("Matriz Identidade 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(identidade[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

