import java.util.Scanner;
public class exercicio18{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("## Triângulo de asteriscos ##");

        System.out.print("Informe a quantidade de linhas: ");
        int linhas = entrada.nextInt();

        for (int i = 1; i <= linhas; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


