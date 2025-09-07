import java.util.Scanner;
public class exercicio22 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] vetor = new int[10];
        boolean existe = false;
        int contador = 0;

        System.out.println("## Identificador de números maiores que 25 ##");
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("V[" + i + "]: ");
            vetor[i] = entrada.nextInt();
        }
        System.out.println("\nNúmeros maiores que 25 encontrados:");
        for (int i = 0; i < 10; i++) {
            if (vetor[i] > 25) {
                System.out.println("Valor: " + vetor[i] + " na posição V[" + i + "]");
                contador++;
                existe = true;
            }
        }
        if (!existe) {
            System.out.println("Não existe nenhum número superior a 25 no vetor.");
        } else {
            System.out.println("\nQuantidade de números superiores a 25: " + contador);
        }
    }
}

