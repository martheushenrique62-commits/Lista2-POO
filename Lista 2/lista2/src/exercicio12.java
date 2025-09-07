import java.util.Scanner;
public class exercicio12 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nome, opcao;
        int n1, n2, media;

        do {
            System.out.println("## Cálculo de nota ##");

            System.out.println("nforme o nome do aluno: ");
            nome = entrada.nextLine();

            System.out.println("Informe a nota do grau A: ");
            n1 = entrada.nextInt();

            while (n1 < 0 || n1 > 10) {
                System.out.println("Nota inválida.Informe a nota do grau A:");
                n1 = entrada.nextInt();
            }
            System.out.println("Inforem a nota do grau B: ");
            n2 = entrada.nextInt();

            while (n2 < 0 || n2 > 10) {
                System.out.println("Nota inválida.Informe a nota do grau B:");
                n2 = entrada.nextInt();
            }
            media = (n1 + n2) / 2;

            System.out.println("Aluno: " + nome);
            System.out.println("Nota grau A: " + n1);
            System.out.println("Nota grau B: " + n2);
            System.out.println("O aluno: " + nome + " tem a média de: " + media);
            System.out.print("\nDeseja calcular novamente? (sim/nao): ");
            entrada.nextLine();
            opcao = entrada.nextLine();

        } while (opcao.equalsIgnoreCase("sim"));

        System.out.println("Programa encerrado. ");
    }

}

