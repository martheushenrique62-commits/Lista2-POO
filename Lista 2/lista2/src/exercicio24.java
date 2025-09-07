import java.util.Scanner;
public class exercicio24{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int codigo;
        double[] vetor = new double[10];

        System.out.print("Digite o código (0 = sair, 1 = ordem direta, 2 = ordem inversa): ");
        codigo = entrada.nextInt();

        if (codigo == 0) {
            System.out.println("Programa encerrado.");
            return;
        }
        System.out.println("Digite 10 números reais:");
        for (int i = 0; i < 10; i++) {
            System.out.print("V[" + i + "]: ");
            vetor[i] = entrada.nextDouble();
        }
        if (codigo == 1) {
            System.out.println("\nVetor na ordem direta:");
            for (int i = 0; i < 10; i++) {
                System.out.print(vetor[i] + " ");
            }
        } else if (codigo == 2) {
            System.out.println("\nVetor na ordem inversa:");
            for (int i = 9; i >= 0; i--) {
                System.out.print(vetor[i] + " ");
            }
        } else {
            System.out.println("Código inválido!");
        }
    }
}

