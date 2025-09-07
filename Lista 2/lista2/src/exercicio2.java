import java.util.Scanner;
public class exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nome;
        int idade;

        System.out.println("## Dados eleição ##");

        System.out.println("Informe o seu nome:");
        nome = entrada.nextLine();

        System.out.println("Informe a sua idade:");
        idade = entrada.nextInt();

        if (idade < 16) {
            System.out.println(nome + " você não tem o direito de votar ainda.");

        }if (idade == 16 || idade == 17) {
                System.out.println(nome + " você é eleitor facultativo.");

            }
            if (idade >= 18 && idade <= 65) {
                System.out.println(nome + " você é eleitor obrigatório.");

            }else {
                System.out.println(nome + " você é eleitor dispensado.");
            }
        }
    }
