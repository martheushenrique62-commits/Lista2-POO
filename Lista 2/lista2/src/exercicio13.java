import java.util.Scanner;
public class exercicio13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int senha, opc;

        System.out.println("## Senha sistema ##");

        System.out.println("Configure a senha do sistema: ");
        senha = entrada.nextInt();

        do {
            System.out.print("Qual é a senha? ");
            opc = entrada.nextInt();

            if (opc != senha) {
                System.out.println("Senha incorreta! Tente novamente.");
            }

        } while (opc != senha);

        System.out.println("Senha correta! Seja bem-vindo ao sistema.");

        entrada.close();
    }
}
