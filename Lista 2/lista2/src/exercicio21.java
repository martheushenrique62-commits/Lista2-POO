import java.util.Scanner;
public class exercicio21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double[] vetor = new double[15];

        System.out.println("## Raíz quadrada ##");
        System.out.println("Digite 15 números inteiros:");
        for (int i = 0; i < 15; i++) {
            int num = entrada.nextInt();

            if (num < 0) {
                vetor[i] = -1;
            } else {
                vetor[i] = Math.sqrt(num);
            }
        }
        System.out.println("\nValores armazenados no vetor:");
        for (int i = 0; i < 15; i++) {
            System.out.println("V[" + i + "] = " + vetor[i]);
        }
    }
}