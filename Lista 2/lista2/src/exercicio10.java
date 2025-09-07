import java.util.Scanner;
public class exercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int v;
        long fatorial = 1;

        System.out.println("## Cálculo fatorial ##");

        System.out.print("Insire um valor: ");
        v = entrada.nextInt();

        if (v < 0) {
            System.out.println("Erro: não é possível calcular fatorial de número negativo. Insire um valor: ");
            v = entrada.nextInt();

            for (int i = 1; i <= v; i++) {
                fatorial *= i;
            }
            System.out.println("A fatorial de:" + v + " é: " + fatorial);

        } else {
            for (int i = 1; i <= v; i++) {
                fatorial *= i;
            }
            System.out.println("A fatorial de:" + v + " é: " + fatorial);

        }
    }
}