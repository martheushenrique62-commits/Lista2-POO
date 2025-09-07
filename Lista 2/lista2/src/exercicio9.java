import java.util.Scanner;
public class exercicio9 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        double x;
        int y;
        double resultado = 1;

        System.out.println("## Clálculo exponencial ##");

        System.out.print("Digite o valor de x: ");
        x = entrada.nextDouble();

        System.out.print("Digite o valor de y (inteiro): ");
        y = entrada.nextInt();

        if (y >= 0) {
            for (int i = 0; i < y; i++) {
                resultado *= x;
            }

        } else {

            for (int i = 0; i < -y; i++) {
                resultado *= x;
            }

            resultado = 1 / resultado;
        }

        System.out.printf("%.2f^%d = %.2f\n", x, y, resultado);

    }
}
