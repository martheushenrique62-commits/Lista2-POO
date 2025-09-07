import java.util.Scanner;
public class exercicio14 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double Mmedia = -1, mMedia = 11;
        double totalA = 0, somaM = 0;
        double contA = 0, contE = 0, contR = 0;
        String nome, nomeMme = "", nomemMe = "";

        System.out.println("## Cálculo média ##");

        while (true) {
            System.out.print("Digite o nome do aluno (ou 'sair' para encerrar): ");
            nome = entrada.nextLine();

            if (nome.equalsIgnoreCase("sair")) {
                break;
            }

            double n1, n2;

            do {
                System.out.print("Informe a nota N1: ");
                n1 = entrada.nextDouble();
                if (n1 < 0 || n1 > 10) {
                    System.out.println("Nota inválida!");
                }
            } while (n1 < 0 || n1 > 10);

            do {
                System.out.print("Informe a nota N2: ");
                n2 = entrada.nextDouble();
                if (n2 < 0 || n2 > 10) {
                    System.out.println("Nota inválida!");
                }
            } while (n2 < 0 || n2 > 10);

            entrada.nextLine();

            double media = (n1 + n2) / 2;
            somaM += media;
            totalA++;

            System.out.println("A média aritmética: " + media);

            if (media <= 3) {
                System.out.println("Situação: Reprovado.");
                contR++;
            } else if (media <= 7) {
                System.out.println("Situação: Exame.");
                contE++;
            } else {
                System.out.println("Situação: Aprovado.");
                contA++;
            }

            if (media > Mmedia) {
                Mmedia = media;
                nomeMme = nome;
            }
            if (media < mMedia) {
                mMedia = media;
                nomemMe = nome;
            }

            System.out.println("-------------------");
        }

        if (totalA > 0) {
            double mediaClasse = somaM / totalA;

            System.out.println("\n=== Estatísticas da turma ===");
            System.out.println("Total de alunos: " + totalA);
            System.out.println("Total de Aprovados: " + contA);
            System.out.println("Total de Reprovados: " + contR);
            System.out.println("Exame: " + contE);
            System.out.println("Média da classe: " + mediaClasse);
            System.out.println("Maior média: " + Mmedia + " - " + nomeMme);
            System.out.println("Menor média: " + mMedia + " - " + nomemMe);
        } else {
            System.out.println("Nenhum aluno foi cadastrado.");
        }

        entrada.close();
    }
}
