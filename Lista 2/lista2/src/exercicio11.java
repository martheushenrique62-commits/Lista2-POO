import java.util.Scanner;
public class exercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int div, pi, pf;

        System.out.println("## números divisíveis ##");

        System.out.println("Informe o valor do divisor: ");
        div = entrada.nextInt();

        System.out.print("Informe o início do intervalo: ");
        pi = entrada.nextInt();

        System.out.print("Informe o fim do intervalo: ");
        pf = entrada.nextInt();

        if (pi > pf) {
            int temp = pi;
            pi = pf;
            pf = temp;
        }

        System.out.print("Números divisíveis por " + div + " no intervalo de " + pi + " a " + pf + ": ");

        boolean primeiro = true;
        for (int i = pi; i <= pf; i++) {
            if (i % div == 0) {
                if (!primeiro) {
                    System.out.print(", ");
                }
                System.out.print(i);
                primeiro = false;
            }
        }

        System.out.println();
    }
}
