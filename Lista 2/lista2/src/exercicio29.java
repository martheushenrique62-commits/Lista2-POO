import java.util.*;
public class exercicio29 {
    public static int sorteia(int limitInf, int limitSup) {
        Random random = new Random();
        return random.nextInt(limitSup - limitInf + 1) + limitInf;
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int limiteInferior, limiteSuperior;
        final int TAMANHO = 1000;

        System.out.print("Informe o limite inferior: ");
        limiteInferior = entrada.nextInt();

        System.out.print("Informe o limite superior: ");
        limiteSuperior = entrada.nextInt();

        if (limiteSuperior - limiteInferior + 1 < TAMANHO) {
            System.out.println("Erro: o intervalo não possui elementos suficientes para preencher o vetor com valores distintos!");
            return;
        }

        int[] vetor = new int[TAMANHO];

        Set<Integer> numerosGerados = new HashSet<>();

        int i = 0;
        while (i < TAMANHO) {
            int num = sorteia(limiteInferior, limiteSuperior);
            if (numerosGerados.add(num)) {
                vetor[i] = num;
                i++;
            }
        }
        System.out.println("Vetor preenchido com valores distintos:");
        for (int j = 0; j < TAMANHO; j++) {
            System.out.print(vetor[j] + " ");
        }
    }
}

