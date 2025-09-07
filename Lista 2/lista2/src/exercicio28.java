import java.util.Scanner;
public class exercicio28 {
    public static long fatorial(int n) {
        long fat = 1;
        for (int i = 2; i <= n; i++) {
            fat *= i;
        }
        return fat;
    }
    public static long arranjo(int n, int p) {
        return fatorial(n) / fatorial(n - p);
    }

    public static long combinacao(int n, int p) {
        return fatorial(n) / (fatorial(p) * fatorial(n - p));
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("## Arranjo e combinação ##");
        System.out.print("Digite o valor de N: ");
        int n = entrada.nextInt();

        System.out.print("Digite o valor de P: ");
        int p = entrada.nextInt();

        if (p > n) {
            System.out.println("Erro: P não pode ser maior que N!");
        } else {
            long Anp = arranjo(n, p);
            long Cnp = combinacao(n, p);

            System.out.println("\nResultados:");
            System.out.println("A(" + n + "," + p + ") = " + Anp);
            System.out.println("C(" + n + "," + p + ") = " + Cnp);
        }
    }
}
