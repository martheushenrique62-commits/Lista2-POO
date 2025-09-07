import java.util.Scanner;
public class exercicio6 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        int cod;

        System.out.println("## Classisficação de produtos ##");

        System.out.println("Insire um código: (de 1 até 15) ");
        cod = entrada.nextInt();

        while(cod < 1 || cod > 15){
        System.out.println("código inválido. Insire um código: (de 1 até 15) ");
            cod = entrada.nextInt();
        }
        if (cod == 1){
            System.out.println("O o produto do código: " + cod + " recebeu a classificação: Alimento não-perecível");

        }else if (cod >= 2 && cod <= 4){
            System.out.println("O o produto do código: " + cod + " recebeu a classificação: Alimento perecível");

        }else if (cod >= 5 && cod <= 6){
            System.out.println("O o produto do código: " + cod + " recebeu a classificação: Vestuário");

        }else if (cod ==7){
            System.out.println("O o produto do código: " + cod + " recebeu a classificação: Higiene Pessoal");

        }else if (cod >= 8 && cod<= 15){
            System.out.println("O o produto do código: " + cod + " recebeu a classificação: Limoeza e utensílios domésticos");
        }
    }
}
