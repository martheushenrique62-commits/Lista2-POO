import java.util.Scanner;
public class exercicio25 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int N;

        do {
            System.out.print("Digite o tamanho dos vetores (N <= 10): ");
            N = entrada.nextInt();
        } while (N <= 0 || N > 10);

        double[] V1 = new double[N];
        double[] V2 = new double[N];
        char[] Op = new char[N];
        double[] Resul = new double[N];

        System.out.println("\nDigite os elementos do vetor V1:");
        for (int i = 0; i < N; i++) {
            System.out.print("V1[" + i + "]: ");
            V1[i] = entrada.nextDouble();
        }

        System.out.println("\nDigite os elementos do vetor V2:");
        for (int i = 0; i < N; i++) {
            System.out.print("V2[" + i + "]: ");
            V2[i] = entrada.nextDouble();
        }

        System.out.println("\nDigite os operadores (+, -, *, /):");
        for (int i = 0; i < N; i++) {
            System.out.print("Op[" + i + "]: ");
            Op[i] = entrada.next().charAt(0);
        }

        for (int i = 0; i < N; i++) {
            switch (Op[i]) {
                case '+':
                    Resul[i] = V1[i] + V2[i];
                    break;
                case '-':
                    Resul[i] = V1[i] - V2[i];
                    break;
                case '*':
                    Resul[i] = V1[i] * V2[i];
                    break;
                case '/':
                    if (V2[i] != 0) {
                        Resul[i] = V1[i] / V2[i];
                    } else {
                        System.out.println("Erro: divisão por zero na posição " + i);
                        Resul[i] = 0;
                    }
                    break;
                default:
                    System.out.println("Operador inválido na posição " + i);
                    Resul[i] = 0;
            }
        }

        System.out.println("\nResultado (Resul):");
        for (int i = 0; i < N; i++) {
            System.out.println("Resul[" + i + "] = " + Resul[i]);
        }
    }
}
