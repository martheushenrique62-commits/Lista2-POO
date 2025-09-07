import java.util.Scanner;
public class exercicio26 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] vetor = new int[10];

        System.out.println("## números distintos ##");
        System.out.println("Digite 10 números inteiros distintos:");

        for (int i = 0; i < 10; i++) {
            int num;
            boolean repetido;

            do {
                repetido = false;
                System.out.print("V[" + i + "]: ");
                num = entrada.nextInt();

                for (int j = 0; j < i; j++) {
                    if (vetor[j] == num) {
                        System.out.println("Número repetido! Digite outro.");
                        repetido = true;
                        break;
                    }
                }
            } while (repetido);

            vetor[i] = num;
        }
        System.out.println("\nVetor final (sem números repetidos):");
        for (int i = 0; i < 10; i++) {
            System.out.print(vetor[i] + " ");
        }
    }
}

