import java.util.Scanner;
public class exercicio1 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int a, b;

        System.out.println("## números divisíveis ##");

        System.out.println("Insire um número para A: ");
        a = entrada.nextInt();

        System.out.println("Insire um número para B: ");
        b = entrada.nextInt();

        if (a % b == 0) {
            System.out.println("O número:" + a + " é divisível por: " + b);

        }else {
            System.out.println("O número:" + a + " não é divisível por: " + b);
        }
    }
}
