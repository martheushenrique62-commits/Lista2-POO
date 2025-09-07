import java.util.Scanner;
public class exercicio15 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double saldo = 0;
        String opcao;

        do {
            System.out.println("\n=== Banco Simples ===");
            System.out.println("(a) Consulta saldo");
            System.out.println("(b) Saque");
            System.out.println("(c) Depósito");
            System.out.println("(d) Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextLine();

            if (opcao.equalsIgnoreCase("a")) {
                System.out.println("Seu saldo é: R$ " + saldo);
            } else if (opcao.equalsIgnoreCase("b")) {
                System.out.print("Digite o valor do saque: ");
                double saque = entrada.nextDouble();
                entrada.nextLine();

                if (saque <= saldo) {
                    saldo -= saque;
                    System.out.println("Saque realizado! Novo saldo: R$ " + saldo);
                }
                else {
                    System.out.println("Saldo insuficiente!");
                }
            }
            else if (opcao.equalsIgnoreCase("c")) {
                System.out.print("Digite o valor do depósito: ");

                double deposito = entrada.nextDouble();
                entrada.nextLine(); // Limpar buffer
                saldo += deposito;
                System.out.println("Depósito realizado! Novo saldo: R$ " + saldo);
            }
            else if (opcao.equalsIgnoreCase("d")) {
                System.out.println("Saindo do sistema...");
            }
            else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
        while (!opcao.equalsIgnoreCase("d"));

        entrada.close();
    }
}
