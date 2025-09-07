import java.util.Scanner;
public class exercicio5 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        String nome;
        int n1, n2, n3;
        double media, mediaEx;

        System.out.println("## Cálculo de notas ##");

        System.out.println("Informe o seu nome:");
        nome = entrada.nextLine();

        System.out.println("Informe a sua nota N1:");
        n1 = entrada.nextInt();
        while (n1 < 0 || n1 > 10){

            System.out.println("nota inválida. Informe a sua nota N1:");
            n1 = entrada.nextInt();
        }
        System.out.println("Informe a sua nota N2:");
        n2 = entrada.nextInt();
        while (n2 < 0 || n2 > 10) {

            System.out.println("nota inválida. Informe a sua nota N2:");
            n2 = entrada.nextInt();
        }
        System.out.println("Informe a sua nota N3:");
        n3 = entrada.nextInt();
         while (n3 < 0 || n3 > 10) {

             System.out.println("nota inválida. Informe a sua nota N3:");
             n3 = entrada.nextInt();
         }
            mediaEx = (n1 + n2 + n3) / 3;

            media = (n1 + (n2 * 2) + (n3 * 3) + mediaEx) / 7;

            System.out.printf("%s, sua média dos exercícios foi: %.2f%n", nome, mediaEx);
            System.out.printf("Sua média geral foi: %.2f%n", media);

            if(media >=9.0 && media <=10){
                System.out.println("Conceito: A ");
                System.out.println("Situação: Aprovado ");

            }else if(media >= 7.5 && media < 9.0){
                System.out.println("Conceito: B ");
                System.out.println("Situação: Aprovado ");

            } else if(media >= 6.0 && media < 7.5){
                System.out.println("Conceito: C ");
                System.out.println("Situação: Aprovado ");

            } else if(media >= 4.0 && media < 6.0){
                System.out.println("Conceito: D ");
                System.out.println("Situação: Reprovado ");

            }else {
                System.out.println("Conceito: E");
                System.out.println("Situação: Reprovado ");
            }
        }
 }

