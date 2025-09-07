import java.util.Scanner;
public class exercicio20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] vetor = new int[10];

        System.out.println("## Posição Vetor ##");
        System.out.println("Informe 10 números inteiros diferentes:");
        for (int i = 0; i < 10; i++) {
            System.out.print("V[" + i + "]: ");
            vetor[i] = entrada.nextInt();
        }
        int menor = vetor[0];
        int maior = vetor[0];
        int posMenor = 0;
        int posMaior = 0;

        for (int i = 1; i < 10; i++) {
            if (vetor[i] < menor) {
                menor = vetor[i];
                posMenor = i;
            }
            if (vetor[i] > maior) {
                maior = vetor[i];
                posMaior = i;
            }
        }
        System.out.println("O menor elemento do vetor é " + menor + " e sua posição dentro do vetor é: V[" + posMenor + "].");
        System.out.println("Já o maior elemento é " + maior + " e está na posição V[" + posMaior + "].");
    }
}