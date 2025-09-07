import java.util.*;
public class exercicio27{
    public static int sorteia(int limitInf, int limitSup) {
        Random rand = new Random();
        return rand.nextInt(limitSup - limitInf + 1) + limitInf;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int limitInf, limitSup;

        do {
            System.out.print("Digite o limite inferior: ");
            limitInf = entrada.nextInt();
            System.out.print("Digite o limite superior: ");
            limitSup = entrada.nextInt();

            if (limitInf >= limitSup) {
                System.out.println("Erro! O limite inferior deve ser menor que o superior.");
            }
        } while (limitInf >= limitSup);

        int[] A = new int[10];
        int[] B = new int[10];

        for (int i = 0; i < 10; i++) {
            A[i] = sorteia(limitInf, limitSup);
            B[i] = sorteia(limitInf, limitSup);
        }

        int[] Soma = new int[10];
        for (int i = 0; i < 10; i++) {
            Soma[i] = A[i] + B[i];
        }

        ArrayList<Integer> inter = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (A[i] == B[j] && !inter.contains(A[i])) {
                    inter.add(A[i]);
                }
            }
        }
        int[] Interseccao = inter.stream().mapToInt(Integer::intValue).toArray();

        ArrayList<Integer> dif = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            boolean encontrado = false;
            for (int j = 0; j < 10; j++) {
                if (A[i] == B[j]) {
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado && !dif.contains(A[i])) {
                dif.add(A[i]);
            }
        }
        int[] Diferenca = dif.stream().mapToInt(Integer::intValue).toArray();

        int[] Intercalacao = new int[20];
        for (int i = 0, j = 0; i < 10; i++) {
            Intercalacao[j++] = A[i];
            Intercalacao[j++] = B[i];
        }


        System.out.println("\nVetor A: " + Arrays.toString(A));
        System.out.println("Vetor B: " + Arrays.toString(B));
        System.out.println("Soma: " + Arrays.toString(Soma));
        System.out.println("Interseccao: " + Arrays.toString(Interseccao));
        System.out.println("Diferenca (A - B): " + Arrays.toString(Diferenca));
        System.out.println("Intercalacao: " + Arrays.toString(Intercalacao));
    }
}
