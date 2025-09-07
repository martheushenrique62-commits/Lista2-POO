import java.util.Scanner;
public class exercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int sal = 0, cod = 0;
        double salF = 0;

        System.out.println("Insire o código de cargo do funcionário: (1 até 5) ");
        cod = entrada.nextInt();

        while (cod < 1 || cod > 5) {
            System.out.println("Código inválido. Digite novamente (1 a 5): ");
            cod = entrada.nextInt();
        }

        System.out.println("Insire o seu salário: ");
        sal = entrada.nextInt();

        if (cod == 1) {
            salF = sal + (sal * 0.50);
            System.out.println("Cargo: Escrituário");
            System.out.println("O salário com o aumento de 50%: R$ " + salF);

        }
        if (cod == 2) {
            salF = sal + (sal * 0.35);
            System.out.println("Cargo: Secretário");
            System.out.println("O salário com o aumento de 35%: R$ " + salF);

        }
        if (cod == 3) {
            salF = sal + (sal * 0.20);
            System.out.println("Cargo: Caixa");
            System.out.println("O salário com o aumento de 20%: R$ " + salF);

        }
        if (cod == 4) {
            salF = sal + (sal * 0.10);
            System.out.println("Cargo: Gerente");
            System.out.println("O salário com o aumento de 10%: R$ " + salF);

        }
        if (cod == 5) {
            System.out.println("Cargo: Diretor");
            System.out.println("O salário do Diretor não recebe aumento: R$ " + sal);
        }
    }
}