import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class maiorParaMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        // Lendo os números
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print((i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }

        // Inicializando maior e menor
        int maior = numeros[0];
        int menor = numeros[0];

        // Encontrando maior e menor
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        // Resultado
        System.out.println("\nMaior número: " + maior);
        System.out.println("Menor número: " + menor);
    }
}