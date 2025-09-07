import java.util.Scanner;
public class exercicio23 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[10];
        int[] divisores = new int[5];

        System.out.println("Digite 10 números inteiros (vetor principal):");
        for (int i = 0; i < 10; i++) {
            System.out.print("Num[" + i + "]: ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("\nDigite 5 números inteiros (possíveis divisores):");
        for (int i = 0; i < 5; i++) {
            System.out.print("Divis[" + i + "]: ");
            divisores[i] = entrada.nextInt();
        }

        System.out.println("\nSaída:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Número " + numeros[i] + ":");
            boolean temDivisor = false;

            for (int j = 0; j < 5; j++) {
                if (divisores[j] != 0 && numeros[i] % divisores[j] == 0) {
                    System.out.println("  Divisível por " + divisores[j] + " na posição " + j);
                    temDivisor = true;
                }
            }
            if (!temDivisor) {
                System.out.println("  (Nenhum divisor encontrado no vetor)");
            }
        }
    }
}
